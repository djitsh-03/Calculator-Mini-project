package com.example.calculator;

import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private StringBuilder expression;
    private StringBuilder expMemory;

    private static final String TAG = "djiCalc";
    private static final String DISPLAY_KEY = "DisplayKey";
    private static final String VALUE_KEY = "ValueKey";

//    private static final Stack<Double> numStack = new Stack<>();
//    private static final Queue<Character> opQueue = new LinkedList<>();


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        expMemory = new StringBuilder();
        expression = new StringBuilder();
        if (savedInstanceState != null){
            expression.append(savedInstanceState.getString(VALUE_KEY));
        }

        ActionBar actionBar = getSupportActionBar();
        if(actionBar != null){
            ColorDrawable colorDrawable = new ColorDrawable(getColor(R.color.colorPrimary));
            actionBar.setBackgroundDrawable(colorDrawable);
        }
//        TextView tv = findViewById(R.id.textView);
//        tv.setText(expression.toString());
    }

    @Override
    protected void onStart() {
        super.onStart();
    }

    @Override
    protected void onResume() {
        super.onResume();
    }

    @Override
    protected void onPause() {
        super.onPause();
    }

    @Override
    protected void onRestart() {
        super.onRestart();
    }


    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        super.onCreateOptionsMenu(menu);
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.menu, menu);
        return true;
    }

    public void onClick(View view){
        Log.i(TAG, "Button was Clicked!");
        int id = view.getId();
//        Numbers
        if (id == R.id.buttonOne){
            expression.append("1");
        }else if (id == R.id.buttonTwo){
            expression.append("2");
        }else if (id == R.id.buttonThree){
            expression.append("3");
        }else if (id == R.id.buttonFour){
            expression.append("4");
        }else if (id == R.id.buttonFive){
            expression.append("5");
        }else if (id == R.id.buttonSix){
            expression.append("6");
        }else if (id == R.id.buttonSeven){
            expression.append("7");
        }else if (id == R.id.buttonEight){
            expression.append("8");
        }else if (id == R.id.buttonNine){
            expression.append("9");
        }else if (id == R.id.buttonZero){
            expression.append("0");
        }

//        Operating Sign
        else if (id == R.id.buttonMinus){
            expression.append(" - ");
        }else if (id == R.id.buttonPlus){
            expression.append(" + ");
        }else if (id == R.id.buttonMultiply) {
            expression.append(" x ");
        }else if (id == R.id.buttonDivide) {
            expression.append(" / ");
        }else if (id == R.id.buttonExponential) {
            expression.append(" ^ ");
        }else if (id == R.id.buttonLParenthesis) {
            expression.append(" ( ");
        }else if (id == R.id.buttonRParenthesis) {
            expression.append(" ) ");
        }else if (id == R.id.buttonSignChange) {
            expression = flipSign(expression);

        }else if (id == R.id.buttonEquals) {
            try {
                double result = Calculator1.evaluate(expression.toString());
                expression.setLength(0);
                expression.append(result);
            } catch (Exception e) {
                showToast("Syntax Error");
            }
        }

//        Functions
        else if (id == R.id.buttonAllClear) {
            expression.setLength(0);
        }else if (id == R.id.buttonClear) {
            if(expression.length()>0){
                expression.deleteCharAt(expression.length()-1);
            }
        }else if (id == R.id.buttonMS) {
            expMemory.setLength(0);
            expMemory.append(expression.toString());
        }else if (id == R.id.buttonMR) {
           expression.append(expMemory);
        }


        TextView tv = findViewById(R.id.textView);
        tv.setText(expression.toString());
    }




    private StringBuilder flipSign(StringBuilder expression) {
        String expr = expression.toString().trim();

        if (expr.isEmpty()) {
            return expression;
        }

        String[] tokens = expr.split("\\s+");
        String lastToken = tokens[tokens.length - 1];

        try {
            double lastNum = Double.parseDouble(lastToken);
            tokens[tokens.length - 1] = Double.toString(lastNum * -1);
            return new StringBuilder(String.join(" ", tokens));
        } catch (NumberFormatException e) {
            return new StringBuilder(expr);
        }
    }


    private void showToast(String message){
        int duration = Toast.LENGTH_SHORT;
        Toast toast = Toast.makeText(this, message, duration);
        toast.show();
    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        String displayStr = savedInstanceState.getString(DISPLAY_KEY);
        TextView tv = findViewById(R.id.textView);
        tv.setText(displayStr);
        super.onRestoreInstanceState(savedInstanceState);
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        TextView tv = findViewById(R.id.textView);
        outState.putString(DISPLAY_KEY, tv.getText().toString());
        outState.putString(VALUE_KEY, expression.toString() );
        super.onSaveInstanceState(outState);
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        super.onOptionsItemSelected(item);
        Intent intent = new Intent(this, AboutActivity.class);
        startActivity(intent);
//        How do I add extra

//
//        krskri.putExtra()
        return true;
    }
}