package app.ethanprunty.inspo

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.TextAutoSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import app.ethanprunty.inspo.ui.theme.InspoTheme
import androidx.compose.ui.platform.LocalUriHandler

import java.time.LocalDate
import kotlin.random.Random

val randomNumberGenerator = Random(generateHashFromDate().toLong())
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            InspoTheme {
                DisplayPrompt()
            }
        }
    }
}

@Composable
fun DisplayPrompt() {

    val context = LocalContext.current

    var prompt by remember { mutableStateOf(selectPromptFromHash(context)) }
    val uriHandler = LocalUriHandler.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .combinedClickable(
                onClick = { prompt = selectPromptRandomly(context) },
                onLongClick = { uriHandler.openUri("https://github.com/Ethan-Prunty/Inspo/issues/new?template=1-suggest-words.yml") },
                onDoubleClick = { uriHandler.openUri("https://github.com/Ethan-Prunty/Inspo") }),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,

    ){

            Text(
                text = prompt,
                color = MaterialTheme.colorScheme.primary,
                autoSize = TextAutoSize.StepBased(),
                maxLines = 1,
                modifier = Modifier
                    .padding(25.dp)

            )
        }

    }

fun generateHashFromDate(): String {
    val date = LocalDate.now()
    val hash = date.hashCode()

    return hash.toString()
}

fun getPromptsListFromFile(context: Context): List<String> {
    val rawFile = context.assets.open("prompts.txt").bufferedReader().readLines()

    val promptList = mutableListOf<String>()
    rawFile.forEach { word -> promptList.add(word) }

    return rawFile
}

fun selectPromptFromHash(context: Context): String {
    val hash = generateHashFromDate().toUInt()
    val prompts = getPromptsListFromFile(context)
    val numberOfPrompts = prompts.count().toUInt()

    val selectedPrompt = prompts[(hash % numberOfPrompts).toInt()]

    return selectedPrompt
}

fun selectPromptRandomly(context: Context): String{
    val prompts = getPromptsListFromFile(context)
    val numberOfPrompts = prompts.count()

    var selectedIndex = randomNumberGenerator.nextInt()
    if (selectedIndex < 0) {
        selectedIndex *= -1
    }

    val selectedPrompt = prompts[(selectedIndex % numberOfPrompts)]

    return selectedPrompt

}
