package Codemates.Discord.Bot.util;

import java.time.Instant;
import java.util.Calendar;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import Codemates.Discord.Bot.config.WebHandler;
import Codemates.Discord.Bot.info.CircleInfo;
import net.dv8tion.jda.api.EmbedBuilder;
import net.dv8tion.jda.api.entities.Member;

public class Utility {
	private WebHandler webHandler=new WebHandler();

    //UTC12時(21時)になった場合、施錠状態にする
    public static void dailyReset(CircleInfo circleInfo) {
    	ScheduledExecutorService scheduler=Executors.newScheduledThreadPool(1); //1本のスレッド
        scheduler.scheduleAtFixedRate(() -> {
        	Calendar calendar = Calendar.getInstance();
	        if (calendar.get(Calendar.HOUR_OF_DAY)==12) {
	        	circleInfo.setRoomOp(false);
	        	circleInfo.setRoomId("");
	        }
        },0,1,TimeUnit.HOURS); //(処理内容,遅延,実行間隔,時間単位)
    }
    
    public static boolean hasRoleById(Member mem,String roleid) {
    	return	mem.getRoles().stream()
                 .anyMatch(role -> role.getId().equals(roleid));
    }

    public EmbedBuilder jsonToEmbed(String url) {
        EmbedBuilder eb = new EmbedBuilder();
        if (url == null || url.isBlank()) {
            eb.setDescription("URLが指定されていません。");
            return eb;
        }
        try{
            String json = webHandler.get(url);
            
            if (json == null || json.isBlank()) {
                eb.setDescription("URLの取得に失敗しました。");
                return eb;
            }

            eb = createItemMessage(json);
            return eb;
        }catch(Exception e) {
            eb.setDescription("URLの取得に失敗しました。");
            return eb;
        }
    }


    private EmbedBuilder createItemMessage(String json) throws JsonProcessingException {
        ObjectMapper objectMapper = new ObjectMapper();
        JsonNode item = objectMapper.readTree(json);

        EmbedBuilder eb = new EmbedBuilder()
                .setTitle(item.get("name").asText())
                .setDescription(item.get("description").asText())
                .addField(
                        "貸出状況",
                        item.get("available").asBoolean()
                                ? "貸出可能です"
                                : "貸出中です",
                        false
                )
                .setTimestamp(Instant.now());

        return eb;
    }
}
