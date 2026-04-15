package com.cbtis.plantillabase;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {
    WebView web;
    EditText inputUrl;
    Button btnIr, btnAtras, btnAdelante;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        web = findViewById(R.id.web);
        inputUrl = findViewById(R.id.inputUrl);
        btnIr = findViewById(R.id.btnIr);
        btnAtras = findViewById(R.id.btnAtras);
        btnAdelante = findViewById(R.id.btnAdelante);

        web.getSettings().setJavaScriptEnabled(true);
        web.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                view.loadUrl(url);
                return true;
            }
        });

        web.loadUrl("https://www.google.com");

        btnIr.setOnClickListener(v -> {
            String url = inputUrl.getText().toString();

            if(!url.startsWith("http://") && !url.startsWith("https://")){
                url = "https://" + url;
            }

            web.loadUrl(url);
        });

        btnAtras.setOnClickListener(v -> {
            if(web.canGoBack()){
                web.goBack();
            } else {
                Toast.makeText(this, "No hay página anterior", Toast.LENGTH_SHORT).show();
            }
        });

        btnAdelante.setOnClickListener(v -> {
            if(web.canGoForward()){
                web.goForward();
            } else {
                Toast.makeText(this, "No hay página siguiente", Toast.LENGTH_SHORT).show();
            }
        });
    }
}