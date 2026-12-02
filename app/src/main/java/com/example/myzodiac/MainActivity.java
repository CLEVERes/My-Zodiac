package com.example.myzodiac;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {
    TextView txtvInicial;

    EditText txteFecha;
    DatePicker datePicker;
    Button btnCalcular;
    boolean actualizarDesdePicker = false; //controla el bucle infinito que se produce al actualizar automaticamente

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        txtvInicial = findViewById(R.id.txtvInicial);
        txteFecha = findViewById(R.id.txteFecha);
        btnCalcular = findViewById(R.id.btnCalcular);
        datePicker = findViewById(R.id.datePicker);
        datePicker.setMaxDate(System.currentTimeMillis());// Establece la fecha máxima como la fecha actual



        datePicker.init(datePicker.getYear(), datePicker.getMonth(), datePicker.getDayOfMonth(), (view, year, monthOfYear, dayOfMonth) -> {
            actualizarDesdePicker = true;
            txteFecha.setText(dayOfMonth + "/" + (monthOfYear+1) + "/" + year);
            actualizarDesdePicker = false;
        });

        txteFecha.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

            }

            @Override
            public void afterTextChanged(Editable s) {
                if(actualizarDesdePicker)
                {
                    return;
                }

                if (s.toString().length() == 10)
                {
                    try {
                        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
                        formato.setLenient(false);
                        Date fecha = formato.parse(s.toString());

                        Calendar txteFechaCalendario = Calendar.getInstance();
                        txteFechaCalendario.setTime(fecha);

                        datePicker.updateDate(
                                txteFechaCalendario.get(Calendar.YEAR),
                                txteFechaCalendario.get(Calendar.MONTH),
                                txteFechaCalendario.get(Calendar.DAY_OF_MONTH)
                        );

                    }
                    catch (ParseException pe)
                    {
                        Toast.makeText(MainActivity.this, getString(R.string.errorFecha), Toast.LENGTH_SHORT).show();
                    }
                }
            }
        });


        btnCalcular.setOnClickListener(v -> {
            String fechaTexto = txteFecha.getText().toString().trim();

            if (fechaTexto.isEmpty()) {
                txteFecha.setError(getString(R.string.fechaVacia));
                return;
            }



            try {
                SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
                formato.setLenient(false);
                Date fechaNacimiento = formato.parse(fechaTexto);

                if (fechaNacimiento.after(new Date())) {
                    txteFecha.setError(getString(R.string.fechaPasada));
                    return;
                }

                int yearNacimiento = datePicker.getYear();
                int mounthNacimiento = datePicker.getMonth() + 1; // Los meses en DatePicker son 0-11
                int dayNacimiento = datePicker.getDayOfMonth();

                int yearActual = Calendar.getInstance().get(Calendar.YEAR);
                int mounthActual = Calendar.getInstance().get(Calendar.MONTH) + 1; // Los meses en Calendar son 0-11
                int dayActual = Calendar.getInstance().get(Calendar.DAY_OF_MONTH);
                int edad = yearActual - yearNacimiento;

                if (mounthActual < mounthNacimiento || (mounthActual == mounthNacimiento && dayActual < dayNacimiento)) {
                    edad--;
                }

                String signo = calcularSigno();
                Intent intent = new Intent(MainActivity.this, MainActivity2.class);
                intent.putExtra("edad", edad);
                intent.putExtra("signo", signo);
                startActivity(intent);

            } catch (ParseException pe) {
                txteFecha.setError(getString(R.string.errorFecha));
                return;
            }
        });
    }

    public String calcularSigno()
    {
        String signo = "";
        int day = datePicker.getDayOfMonth();
        int mes = datePicker.getMonth() + 1; // Los meses en DatePicker

        if ((mes == 3 && day >= 21) || (mes == 4 && day <= 19)) {
            signo = getString(R.string.aries);

        } else if ((mes == 4 && day >= 20) || (mes == 5 && day <= 20)) {
            signo = getString(R.string.tauro);

        } else if ((mes == 5 && day >= 21) || (mes == 6 && day <= 20)) {
            signo = getString(R.string.geminis);

        } else if ((mes == 6 && day >= 21) || (mes == 7 && day <= 22)) {
            signo = getString(R.string.cancer);

        } else if ((mes == 7 && day >= 23) || (mes == 8 && day <= 22)) {
            signo = getString(R.string.leo);

        } else if ((mes == 8 && day >= 23) || (mes == 9 && day <= 22)) {
            signo = getString(R.string.virgo);

        } else if ((mes == 9 && day >= 23) || (mes == 10 && day <= 22)) {
            signo = getString(R.string.libra);

        } else if ((mes == 10 && day >= 23) || (mes == 11 && day <= 21)) {
            signo = getString(R.string.escorpio);

        } else if ((mes == 11 && day >= 22) || (mes == 12 && day <= 21)) {
            signo = getString(R.string.sagitario);

        } else if ((mes == 12 && day >= 22) || (mes == 1 && day <= 19)) {
            signo = getString(R.string.capricornio);

        } else if ((mes == 1 && day >= 20) || (mes == 2 && day <= 18)) {
            signo = getString(R.string.acuario);

        } else if ((mes == 2 && day >= 19) || (mes == 3 && day <= 20)) {
            signo = getString(R.string.piscis);
        }
        return signo;
    }
}