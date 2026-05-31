package com.example.tumanovmkfragments;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

public class MainActivity extends AppCompatActivity {

    private View containerStatic;
    private View containerDynamic;
    private View containerFcv;

    private Button btnFrag1, btnFrag2, btnFrag3;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        containerStatic = findViewById(R.id.containerStatic);
        containerDynamic = findViewById(R.id.containerDynamic);
        containerFcv = findViewById(R.id.containerFcv);

        btnFrag1 = findViewById(R.id.btnFrag1);
        btnFrag2 = findViewById(R.id.btnFrag2);
        btnFrag3 = findViewById(R.id.btnFrag3);

        if (savedInstanceState == null) {
            getSupportFragmentManager()
                .beginTransaction()
                .add(R.id.containerDynamic, new SecondFragment(), "frag2")
                .commit();

            getSupportFragmentManager()
                .beginTransaction()
                .add(R.id.containerFcv, new ThirdFragment(), "frag3")
                .commit();
        }

        showFragment(1);
    }

    public void showFragment(int number) {
        containerStatic.setVisibility(View.GONE);
        containerDynamic.setVisibility(View.GONE);
        containerFcv.setVisibility(View.GONE);

        btnFrag1.setAlpha(0.5f);
        btnFrag2.setAlpha(0.5f);
        btnFrag3.setAlpha(0.5f);

        switch (number) {
            case 1:
                containerStatic.setVisibility(View.VISIBLE);
                btnFrag1.setAlpha(1.0f);
                break;
            case 2:
                containerDynamic.setVisibility(View.VISIBLE);
                btnFrag2.setAlpha(1.0f);
                break;
            case 3:
                containerFcv.setVisibility(View.VISIBLE);
                btnFrag3.setAlpha(1.0f);
                break;
        }
    }

    public void onShowFrag1(View view) { showFragment(1); }
    public void onShowFrag2(View view) { showFragment(2); }
    public void onShowFrag3(View view) { showFragment(3); }

    public void replaceInDynamic(androidx.fragment.app.Fragment fragment, String tag) {
        FragmentManager fm = getSupportFragmentManager();
        FragmentTransaction ft = fm.beginTransaction();
        ft.replace(R.id.containerDynamic, fragment, tag);
        ft.addToBackStack(tag);
        ft.commit();
        containerDynamic.setVisibility(View.VISIBLE);
        containerStatic.setVisibility(View.GONE);
        containerFcv.setVisibility(View.GONE);
    }
}
