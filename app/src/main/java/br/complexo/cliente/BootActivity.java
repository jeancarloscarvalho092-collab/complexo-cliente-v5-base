package br.complexo.cliente;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Toast;

/**
 * Cliente Complexo v5 - tela de entrada.
 * Prepara os dados de conexao (servidor/nick) e abre o jogo (SAMP).
 * Na v5 o nick e gerado e salvo no primeiro acesso; na v6 entra a tela de login.
 */
public class BootActivity extends Activity {

    public static final String SERVER_IP = "45.94.31.109";
    public static final int SERVER_PORT = 8271;
    public static final String CLIENT_VERSION = "5.0.0";

    private static final String PREFS = "complexo_cliente";
    private static final String KEY_NICK = "nick";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        SharedPreferences prefs = getSharedPreferences(PREFS, MODE_PRIVATE);
        String nick = prefs.getString(KEY_NICK, null);
        if (nick == null) {
            nick = "Jogador_" + (1000 + (int) (Math.random() * 9000));
            prefs.edit().putString(KEY_NICK, nick).apply();
        }

        Toast.makeText(this, "Complexo RP - conectando como " + nick, Toast.LENGTH_LONG).show();

        Intent intent = new Intent();
        intent.setClassName(getPackageName(), "com.sampmobile.game.SAMP");
        intent.putExtra("server_ip", SERVER_IP);
        intent.putExtra("server_port", SERVER_PORT);
        intent.putExtra("nick", nick);
        intent.putExtra("client_version", CLIENT_VERSION);
        startActivity(intent);
        finish();
    }
}
