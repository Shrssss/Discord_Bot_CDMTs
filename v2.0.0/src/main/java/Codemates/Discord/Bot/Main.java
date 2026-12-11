package Codemates.Discord.Bot;

import Codemates.Discord.Bot.commands.Button;
import Codemates.Discord.Bot.commands.CommandData;
import Codemates.Discord.Bot.commands.SlashCommand;
import Codemates.Discord.Bot.info.BotInfo;
import Codemates.Discord.Bot.info.CircleInfo;
import Codemates.Discord.Bot.util.Utility;
import net.dv8tion.jda.api.JDA;
import net.dv8tion.jda.api.JDABuilder;
import net.dv8tion.jda.api.entities.Activity;
import net.dv8tion.jda.api.hooks.ListenerAdapter;
import net.dv8tion.jda.api.interactions.commands.OptionType;
import net.dv8tion.jda.api.interactions.commands.build.Commands;
import net.dv8tion.jda.api.requests.GatewayIntent;

public class Main extends ListenerAdapter {
	
	private static JDA jda = null;
	public static JDA jda() {
		return jda;
	}

	private static final String BOT_TOKEN = System.getenv("DISCORD_BOT_TOKEN");
	public static final String CHANNEL_ID = System.getenv("DISCORD_CHANNEL_ID");
	
	private static final BotInfo BOT_INFO = new BotInfo();
	private static final CircleInfo CIRCLE_INFO=new CircleInfo();

	public static void main(String[] args) {
		try {
			
			//BotInfo
			BOT_INFO.setVersion("v2.0.0ot");
			BOT_INFO.setDeveloper("R.N.");
			BOT_INFO.setUpdate("02/12/25 DD/MM/YY");
	        
			
			
			
			jda = JDABuilder.createDefault(BOT_TOKEN)
	                .setRawEventsEnabled(true)
	                .enableIntents(GatewayIntent.MESSAGE_CONTENT)
	                .addEventListeners(new SlashCommand(), new Button())
	                .setActivity(Activity.playing("open test"))
	                .build();
			
			jda.updateCommands().queue();
			
			
			//DetaBase.connect();
			
			
	    
	        for (CommandData cmd : CommandData.values()) {
	            jda.upsertCommand(cmd.getName(),cmd.getDescription()).queue();
	        }
	        
	        jda.upsertCommand(
        		Commands.slash("items", "貸出中の備品を表示")
            	.addOption(
					OptionType.STRING,
					"name",
					"検索する備品名",
					true
            	)
		    ).queue();
	        
	        
	        Utility.dailyReset(CIRCLE_INFO); //毎時、時間を参照
	        
	        
	        
	        
	        
		}catch(RuntimeException e) {
			System.err.println("起動失敗：" + e.getMessage());
	        e.printStackTrace();
		}
		
	}

		// //forSlashCommand
	 	// @Override
	 	// public void onSlashCommandInteraction(SlashCommandInteractionEvent event) {
		//  TextChannel channel=jda.getTextChannelById(CHANNEL_ID);
		//  String cmd=event.getName();//ReceiveCommand
	  
	    //     switch(cmd) {
	    //         //roomコマンド
	    //         case "room"-> {
	    //         	CIRCLE_INFO.printRoomCommand(event);
	    //         }
	    //         //botinfoコマンド
	    //         case"botinfo"->{
	    //         	BOT_INFO.printBotInfo(event);
	    //         }
		// 		 //updateinfoコマンド
		// 		 case"updateinfo"->{
		// 			BOT_INFO.printUpdateInfo(event,BotInfo.EASY_UPDATE_INFO);
		// 		 }
        //         //helpコマンド
        //         case"help"->{
        //             BOT_INFO.printHelp(event,CommandData.CMD_INFO);
        //         }
        //         //announceコマンド
        //         case"announce"->{
        //         	//1247737193774977094 <- 本番role
        //         	//1382708559120306238 <- テスト
        //         	if(Utility.hasRoleById(event.getMember(),"1247737193774977094")==true) {
        //             	BOT_INFO.printAnnounce(event,channel);
        //             	event.reply("送信完了。").setEphemeral(true).queue();
        //         	} else event.reply("実行権限を持っていません。").setEphemeral(true).queue();
        //         }
                
	    //         default -> event.reply("不明なコマンドです。\n").setEphemeral(true).queue();
	    //     }
	    // }

	    // //forButton
	    // @Override
	    // public void onButtonInteraction(ButtonInteractionEvent event) {
	    // 	TextChannel channel=jda.getTextChannelById(CHANNEL_ID);
	    //     if (channel==null) return;
	        
	    //     switch (event.getComponentId()) {
	        
        //     	case "unlock"->{
        //             if(CIRCLE_INFO.getRoomOp()==false){
        //         		CIRCLE_INFO.setRoomOp(true);
        //         		event.reply("「解錠」に更新しました。").setEphemeral(true).queue();
        //         		CIRCLE_INFO.printRoomInfo(channel);
        //             }else event.reply("既に解錠されています。").setEphemeral(true).queue();
        //     	}
            	
        //     	case "lock"->{
        //             if(CIRCLE_INFO.getRoomOp()==true){
        //         		CIRCLE_INFO.setRoomOp(false);
        //         		event.reply("「施錠」に更新しました。今日もお疲れ様でした。").setEphemeral(true).queue();
        //         		CIRCLE_INFO.printRoomInfo(channel);
        //             }else event.reply("既に施錠されています。").setEphemeral(true).queue();
        //     	}
            	
        //     	case "seminar1-2"->{
        //     		CIRCLE_INFO.setRoomId("エッグドーム5階 研修室1,2");
        //     		CIRCLE_INFO.printRoomOpenClose(event);
        //     	}
            	
        //     	case "seminar3"->{
        //     		CIRCLE_INFO.setRoomId("エッグドーム5階 研修室3");
        //     		CIRCLE_INFO.printRoomOpenClose(event);
        //     	}

        //     	case "conference3"->{
        //     		CIRCLE_INFO.setRoomId("エッグドーム5階 会議室3");
        //     		CIRCLE_INFO.printRoomOpenClose(event);
        //     	}
            	
        //     	case "otherRoom"->{
        //     		CIRCLE_INFO.setRoomId("その他");
        //     		CIRCLE_INFO.printRoomOpenClose(event);
        //     	}
            	
        //     	case "yes"->{
        //     		CIRCLE_INFO.setRoomId("");
        //     		event.reply("部屋名が初期化されました。再度/roomを実行してください。").setEphemeral(true).queue();
        //     	}
            	
        //     	case "no"->{
        //     		CIRCLE_INFO.printRoomOpenClose(event);
        //     	}
            	
	    //     }
	    // }
	    
	}