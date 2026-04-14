package com.example.paakamal

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdView
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.MobileAds
import com.google.android.gms.ads.interstitial.InterstitialAd
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback

class MainActivity : AppCompatActivity() {

    var mInterstitialAd: InterstitialAd?=null


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

//        initialize the ad
        MobileAds.initialize(applicationContext)
        val adview=findViewById<AdView>(R.id.adView)

        val adRequest= AdRequest.Builder().build()
        adview.loadAd(adRequest)
        loadInterstitialAd()


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val healthy_recipes=findViewById<Button>(R.id.healthy_recipes)
        healthy_recipes.setOnClickListener {
            val intent= Intent(applicationContext, HealthyRecipes::class.java)
            startActivity(intent)
            showInterstitialAd()

        }

        val nutrition=findViewById<Button>(R.id.nutrition_advice)
        nutrition.setOnClickListener {
            val intent=Intent(this,Nutrition::class.java)
            startActivity(intent)
        }

        val meditation=findViewById<Button>(R.id.meditation)
        meditation.setOnClickListener {
            val intent= Intent(this, Meditation::class.java)
            startActivity(intent)
        }

        val hydrationAlert=findViewById<Button>(R.id.hydration_alert)
        hydrationAlert.setOnClickListener {
            val intent= Intent(this, HydrationAlert::class.java)
            startActivity(intent)
        }

        val startExercise=findViewById<Button>(R.id.start_exercise)
        startExercise.setOnClickListener {
            val intent= Intent(this, StartExercise::class.java)
            startActivity(intent)
        }

        val motivation=findViewById<Button>(R.id.daily_motivation)
        motivation.setOnClickListener {
            val intent= Intent(this, DailyMotivation::class.java)
            startActivity(intent)
        }

        val weeklyGoals=findViewById<Button>(R.id.weekly_goals)
        weeklyGoals.setOnClickListener {
            val intent= Intent(this, WeeklyGoals::class.java)
            startActivity(intent)
        }

        val checkProgress=findViewById<Button>(R.id.check_progress)
        checkProgress.setOnClickListener {
            val intent= Intent(this, CheckProgress::class.java)
            startActivity(intent)

        }

    }
//    create a load ad function
fun loadInterstitialAd(){
//    request Ad
    val adrequest= AdRequest.Builder().build()
    InterstitialAd.load(this,
        "ca-app-pub-3940256099942544/1033173712",
        adrequest,
        object : InterstitialAdLoadCallback(){
            override fun onAdLoaded(ad: InterstitialAd) {
                mInterstitialAd=ad
            }

            override fun onAdFailedToLoad(p0: LoadAdError) {
                mInterstitialAd=null
            }
        }
        )

}
//    create the show ad function
    fun showInterstitialAd(){
        if (mInterstitialAd!=null){
            mInterstitialAd?.show(this)
        }
    }

}
