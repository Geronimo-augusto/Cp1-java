package controller;

import VIEW.Principal_GUI;
import VIEW.SplashScreen_GUI;

import javax.swing.*;
import java.util.logging.Level;
import java.util.logging.Logger;

import static VIEW.SplashScreen_GUI.mensagem;
import static VIEW.SplashScreen_GUI.progresso;

public class Util_DAO {

    public static void carrega(SplashScreen_GUI splash){
        new Thread(() -> {
            try {
                for (int i = 0; i <= 100; i++) {
                    final int value = i;
                    SwingUtilities.invokeLater(() -> splash.progresso.setValue(value));

                    if (value == 10) {
                        SwingUtilities.invokeLater(() -> splash.mensagem.setText("Conectando ao banco..."));
                        Thread.sleep(2000);
                    } else if (value <= 30) {
                        SwingUtilities.invokeLater(() -> splash.mensagem.setText("Carregando o sistema..."));
                        Thread.sleep(100);
                    } else if (value <= 99) {
                        SwingUtilities.invokeLater(() -> splash.mensagem.setText("Carregamento quase completo"));
                    }

                    Thread.sleep(60);
                }

                // Após o loop terminar, atualiza a mensagem final e fecha splash
                SwingUtilities.invokeLater(() -> {
                    splash.mensagem.setText("Carregamento completo!");
                    splash.dispose(); // fecha splash
                    new Principal_GUI().setVisible(true); // abre principal
                });

            } catch (InterruptedException ex) {
                ex.printStackTrace();
            }
        }).start();
    }




}
