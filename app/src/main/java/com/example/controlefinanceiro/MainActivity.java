package com.example.controlefinanceiro;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private TextView tvSaldo;
    private EditText etDescricao, etValor;
    private double saldoAtual = 0.0;
    private ArrayList<String> listaHistorico;
    private ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvSaldo = findViewById(R.id.tvSaldo);
        etDescricao = findViewById(R.id.etDescricao);
        etValor = findViewById(R.id.etValor);
        Button btnReceita = findViewById(R.id.btnReceita);
        Button btnDespesa = findViewById(R.id.btnDespesa);
        ListView lvHistorico = findViewById(R.id.lvHistorico);

        listaHistorico = new ArrayList<>();
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, listaHistorico);
        lvHistorico.setAdapter(adapter);

        btnReceita.setOnClickListener(v -> registrarTransacao(true));
        btnDespesa.setOnClickListener(v -> registrarTransacao(false));
    }

    private void registrarTransacao(boolean isReceita) {
        String descricao = etDescricao.getText().toString().trim();
        String valorTexto = etValor.getText().toString().trim();

        if (descricao.isEmpty() || valorTexto.isEmpty()) {
            Toast.makeText(this, "Preencha a descrição e o valor", Toast.LENGTH_SHORT).show();
            return;
        }

        double valor = Double.parseDouble(valorTexto);
        if (valor <= 0) {
            Toast.makeText(this, "Informe um valor maior que zero", Toast.LENGTH_SHORT).show();
            return;
        }

        String prefixo;
        if (isReceita) {
            saldoAtual += valor;
            prefixo = "[+] ";
        } else {
            saldoAtual -= valor;
            prefixo = "[-] ";
        }

        // Atualiza o saldo e a cor (verde se positivo/zero, vermelho se negativo)
        tvSaldo.setText(String.format(Locale.getDefault(), "R$ %.2f", saldoAtual));
        tvSaldo.setTextColor(saldoAtual >= 0 ? Color.parseColor("#2E7D32") : Color.parseColor("#C62828"));

        // Adiciona no topo do histórico
        String item = String.format(Locale.getDefault(), "%s%s: R$ %.2f", prefixo, descricao, valor);
        listaHistorico.add(0, item);
        adapter.notifyDataSetChanged();

        // Limpa os campos
        etDescricao.setText("");
        etValor.setText("");
    }
}