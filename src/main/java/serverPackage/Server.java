package serverPackage;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
    public static void main(String[] args) {
        ServerSocket serverSocket = null;
        Socket clientSocket = null;
        
        try {
            // La première étape : Création du ServerSocket
            // à compléter (TODO)
            serverSocket = new ServerSocket(1234); // Port 1234
            System.out.println("Je suis un serveur en attente la connexion d'un client");
            
            // La deuxième étape : Attente de connexion client
            clientSocket = serverSocket.accept();
            System.out.println("Un client est connecté");
            
            // Ici vous pouvez ajouter la communication avec le client
            // (lecture/écriture de données)
            
        } catch (IOException e) {
            System.err.println("Erreur lors de la connexion : " + e.getMessage());
            e.printStackTrace();
        } finally {
            // La dernière étape : Fermer les sockets
            // à compléter (TODO)
            try {
                if (clientSocket != null && !clientSocket.isClosed()) {
                    clientSocket.close();
                    System.out.println("Socket client fermée");
                }
                if (serverSocket != null && !serverSocket.isClosed()) {
                    serverSocket.close();
                    System.out.println("ServerSocket fermé");
                }
            } catch (IOException e) {
                System.err.println("Erreur lors de la fermeture des sockets : " + e.getMessage());
                e.printStackTrace();
            }
        }
    }
}