
package com.apnabazaar.customer;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.*;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout main = new LinearLayout(this);
        main.setOrientation(LinearLayout.VERTICAL);
        main.setPadding(20, 25, 20, 20);
        main.setBackgroundColor(Color.WHITE);

        TextView title = new TextView(this);
        title.setText("APNA BAZAAR");
        title.setTextSize(28);
        title.setTextColor(Color.rgb(20, 120, 70));
        title.setGravity(Gravity.CENTER);
        title.setPadding(10, 20, 10, 20);
        main.addView(title);

        EditText search = new EditText(this);
        search.setHint("Search products...");
        main.addView(search);

        TextView heading = new TextView(this);
        heading.setText("Welcome to Apna Bazaar");
        heading.setTextSize(21);
        heading.setTextColor(Color.BLACK);
        heading.setPadding(5, 25, 5, 20);
        main.addView(heading);

        String[] products = {
            "Rice",
            "Cooking Oil",
            "Sugar",
            "Wheat Flour",
            "Soap",
            "Biscuits"
        };

        for (String product : products) {
            Button button = new Button(this);
            button.setText(product + "   |   View Product");
            main.addView(button);
        }

        TextView payment = new TextView(this);
        payment.setText("Payment Method: Cash on Delivery");
        payment.setTextSize(16);
        payment.setTextColor(Color.DKGRAY);
        payment.setPadding(5, 25, 5, 10);
        main.addView(payment);

        setContentView(main);
    }
}
