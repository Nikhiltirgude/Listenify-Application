package Listenify;


import java.util.*;

public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        Album a1=new Album("MoonChild Era","Diljit  Dosanjh");
        a1.addSong("Champagne",4.02);
        a1.addSong("Ishq Di Baziyaan",3.55);
        a1.addSong("Hope",2.56);
        a1.addSong("Black And White",4.35);

        Album a2=new Album("Arjit Songs","Arjit Singh");
        a2.addSong("Tu hi toh",3.56);
        a2.addSong("Maahi",5.00);
        a2.addSong("Muskurane",4.55);
        a2.addSong("Channa Mareya",3.56);

        List<Song> playlist=new ArrayList<>();

        a1.addToPlaylist(playlist,1);
        a1.addToPlaylist(playlist,4);

        a2.addToPlaylist(playlist,"Tu hi toh");
        a2.addToPlaylist(playlist,"Maahi");

        int currIdx=3;

        printMenu();
        System.out.println("Now playList "+playlist.get(currIdx).toString());
        playplayList(playlist);
    }

    public static void playplayList(List<Song>playlist){
        Scanner sc = new Scanner(System.in);

        int currIdx=0;

        boolean quit=false;

        while(quit==false){
            int choice=sc.nextInt();
            switch (choice){

                case 1:
                    currIdx++;
                    if(currIdx==playlist.size()){
                        currIdx=0;
                    }
                    System.out.println("Now Playing : "+playlist.get(currIdx).toString());
                    break;

                case 2:
                    currIdx--;
                    if(currIdx==-1){
                        currIdx=0;
                    }
                    System.out.println("Now Playing : "+playlist.get(currIdx).toString());
                    break;

                case 3:
                    System.out.println("Now Playing : "+playlist.get(currIdx).toString());
                    break;

                case 4:
                    Collections.shuffle(playlist);
                    break;

                case 5:
                    printMenu();
                    break;

                case 6:
                    printPlayList(playlist);
                    break;

                case 7:
                    playlist.remove(currIdx);
                    System.out.println("The Song has been Deleted !!");
                    break;

                case 8:
                    quit=true;
                    break;
            }
        }
    }

    public static void printPlayList(List<Song>playlist){

        for(Song song:playlist){
            System.out.println(song.toString());
        }
    }
    public static void printMenu(){

        System.out.println("<<<--------------------------->>>");
        System.out.println("1. Play the next song");
        System.out.println("2. Play the previous song");
        System.out.println("3. Repeat this song");
        System.out.println("4. Shuffle the playlist");
        System.out.println("5. Print the menu !!");
        System.out.println("6. Print the PlayList");
        System.out.println("7. Delete the current song");
        System.out.println("9. Exit from the system .....");
        System.out.println("<<<--------------------------->>>");

        System.out.println("Enter your choice!!");
    }
}
