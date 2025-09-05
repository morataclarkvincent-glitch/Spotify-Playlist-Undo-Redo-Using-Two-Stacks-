/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.spotifyplaylistsimulator;

    import java.util.ArrayList;
import java.util.Scanner;
import java.util.Stack;

/**
 *
 * @author BED
 */
public class SpotifyPlaylistSimulator {
    private static ArrayList<String> playlist = new ArrayList<>();
    private static Stack<ArrayList<String>> undoStack = new Stack<>();
    private static Stack<ArrayList<String>> redoStack = new Stack<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Spotify Playlist Menu ---");
            System.out.println("1. Add song");
            System.out.println("2. Remove last song");
            System.out.println("3. Undo");
            System.out.println("4. Redo");
            System.out.println("5. View playlist");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    addSong(sc);
                    break;
                case 2:
                    removeSong();
                    break;
                case 3:
                    undo();
                    break;
                case 4:
                    redo();
                    break;
                case 5:
                    viewPlaylist();
                    break;
                case 6:
                    System.out.println("Exiting program. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice, try again.");
            }
        } while (choice != 6);

        sc.close();
    }

    // Add a song to the playlist
    private static void addSong(Scanner sc) {
        System.out.print("Enter song name to add: ");
        String song = sc.nextLine();
        saveStateToUndo();
        redoStack.clear(); // Clear redo when new action is taken
        playlist.add(song);
        System.out.println("Song \"" + song + "\" added.");
    }

    // Remove the last song
    private static void removeSong() {
        if (playlist.isEmpty()) {
            System.out.println("Playlist is empty. No song to remove.");
            return;
        }
        saveStateToUndo();
        redoStack.clear();
        String removedSong = playlist.remove(playlist.size() - 1);
        System.out.println("Removed song: " + removedSong);
    }

    // Undo last action
    private static void undo() {
        if (undoStack.isEmpty()) {
            System.out.println("Nothing to undo.");
            return;
        }
        saveStateToRedo();
        playlist = undoStack.pop();
        System.out.println("Undo performed.");
    }

    // Redo last undone action
    private static void redo() {
        if (redoStack.isEmpty()) {
            System.out.println("Nothing to redo.");
            return;
        }
        saveStateToUndo();
        playlist = redoStack.pop();
        System.out.println("Redo performed.");
    }

    // Show the current playlist
    private static void viewPlaylist() {
        if (playlist.isEmpty()) {
            System.out.println("Playlist is empty.");
            return;
        }
        System.out.println("\n--- Current Playlist ---");
        for (int i = 0; i < playlist.size(); i++) {
            System.out.println((i + 1) + ". " + playlist.get(i));
        }
    }

    // Save current state to Undo stack
    private static void saveStateToUndo() {
        undoStack.push(new ArrayList<>(playlist));
    }

    // Save current state to Redo stack
    private static void saveStateToRedo() {
        redoStack.push(new ArrayList<>(playlist));
    }
}


