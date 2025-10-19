package com.example.agricast

import android.os.Bundle
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity
import org.json.JSONArray

class NewsActivity : AppCompatActivity() {

    private lateinit var listView: ListView
    private val newsList = ArrayList<NewsItem>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_news)

        listView = findViewById(R.id.newsList)
        loadNewsData()

        // ✅ Fix: remove "context =" syntax; just pass this
        listView.adapter = NewsAdapter(this, newsList)
    }

    private fun loadNewsData() {
        val jsonData = """
            [
                {"title":"PH approves importation of 3,000MT onions","desc":"Government approves onion imports to prevent shortages."},
                {"title":"Lower prices of farm products","desc":"DA implements SRP to stabilize prices."},
                {"title":"DA bans FMD-susceptible imports","desc":"Philippines halts imports from Hungary to avoid livestock disease."}
            ]
        """.trimIndent()

        val array = JSONArray(jsonData)
        for (i in 0 until array.length()) {
            val obj = array.getJSONObject(i)
            newsList.add(NewsItem(obj.getString("title"), obj.getString("desc")))
        }
    }
}
