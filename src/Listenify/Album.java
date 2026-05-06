package Listenify;

import java.util.ArrayList;
import java.util.List;

public class Album {

    private String albumName;
    private String artistName;

    private List<Song> songList;            //We can either use HashMap for this ...

    public Album(String albumName, String artistName){
        this.artistName=artistName;
        this.albumName=albumName;
        songList=new ArrayList<>();
    }
    public Album(String artistName, List<Song> songList, String albumName) {
        this.artistName = artistName;
        this.songList = songList;
        this.albumName=albumName;
    }

    public Boolean findSong(String title){
        for(Song song:songList){
            if(song.getSongTitle().equalsIgnoreCase(title)) {
                return true;
            }
        }
        return false;
    }

    public String addSong(String title,double duration){
        if(findSong(title)==false){
            Song newSong=new Song(title,duration);
            songList.add(newSong);
            return "New Song is added successfully to the SongList";
        }
        else{
            return "Song is already present in the list";
        }
    }

    public void addToPlaylist(List<Song>playlist,int songNo){
        int idx=songNo-1;

        if(idx<songList.size()) {
            Song song = songList.get(idx);
            playlist.add(song);
        }
    }


    public String addToPlaylist(List<Song>playlist,String title){
        for(Song song:songList){
            if(song.getSongTitle().equalsIgnoreCase(title)){
                playlist.add(song);
                return "Song is added Successfully in playList";
            }
        }
        return "No song found match ";
    }
}
