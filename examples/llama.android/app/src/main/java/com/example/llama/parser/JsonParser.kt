package com.example.llama.parser

import android.util.Log
import org.json.JSONObject
import com.example.llama.model.AlarmEntities
import com.example.llama.model.ParsedIntent

object JsonParser {
    fun parseIntent(json: JSONObject): ParsedIntent {

        val entity = json.getJSONObject("entities")

        return ParsedIntent(

            intent = json.optString("intent"),

            entities = AlarmEntities(

                date = entity.optString("date"),

                time = entity.optString("time"),

                relativeTime = entity.optString("relative_time"),

                repeat = entity.optString("repeat"),

                title = if (entity.isNull("title"))
                    null
                else
                    entity.optString("title")
            )
        )
    }

    fun extractJson(
        response: String
    ): JSONObject? {

        return try {

            val start =
                response.indexOf("{")

            val end =
                response.lastIndexOf("}")

            if (
                start == -1 ||
                end == -1
            ) {
                return null
            }

            val json =
                response.substring(
                    start,
                    end + 1
                )

            JSONObject(json)

        } catch (e: Exception) {

            Log.e(
                "JSON_DEBUG",
                "Parse Failed",
                e
            )

            null
        }
    }
}
