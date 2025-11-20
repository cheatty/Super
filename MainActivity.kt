package com.example.asuper

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.asuper.ui.theme.SuperheroesTheme

data class Hero(
    val nameRes: Int,
    val descriptionRes: Int,
    val imageRes: Int
)

object HeroesRepository {
    val heroes = listOf(
        Hero(R.string.hero1, R.string.description1, R.drawable.in1),
        Hero(R.string.hero2, R.string.description2, R.drawable.in2),
        Hero(R.string.hero3, R.string.description3, R.drawable.in3),
        Hero(R.string.hero4, R.string.description4, R.drawable.in4),
        Hero(R.string.hero5, R.string.description4, R.drawable.in5),
    )


    val previewHeroes = listOf(
        Hero(R.string.hero1, R.string.description1, R.drawable.ic_launcher_foreground),
        Hero(R.string.hero2, R.string.description2, R.drawable.ic_launcher_foreground),
        Hero(R.string.hero3, R.string.description3, R.drawable.ic_launcher_foreground),
        Hero(R.string.hero4, R.string.description4, R.drawable.ic_launcher_foreground),
        Hero(R.string.hero5, R.string.description5, R.drawable.ic_launcher_foreground),
    )
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SuperheroesTheme {
                SuperheroesApp()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SuperheroesApp() {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = "🦸 Super Heroes",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                }
            )
        }
    ) { paddingValues ->
        HeroesList(
            heroes = HeroesRepository.heroes,
            modifier = Modifier.padding(paddingValues)
        )
    }
}

@Composable
fun HeroesList(
    heroes: List<Hero>,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(vertical = 8.dp, horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(heroes) { hero ->
            HeroItem(hero = hero)
        }
    }
}

@Composable
fun HeroItem(hero: Hero) {
    Card(
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(id = hero.imageRes),
                contentDescription = stringResource(hero.nameRes),
                modifier = Modifier
                    .size(80.dp)
                    .clip(CircleShape),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = stringResource(hero.nameRes),
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = stringResource(hero.descriptionRes),
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            Icon(
                imageVector = Icons.Default.Star,
                contentDescription = "Супергерой",
                tint = MaterialTheme.colorScheme.primary
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SuperheroesAppPreview() {
    SuperheroesTheme {
        SuperheroesApp()
    }
}

@Preview(showBackground = true)
@Composable
fun HeroItemPreview() {
    SuperheroesTheme {
        HeroItem(
            hero = Hero(
                nameRes = R.string.hero1,
                descriptionRes = R.string.description1,
                imageRes = R.drawable.ic_launcher_foreground
            )
        )
    }
}

@Preview(showBackground = true)
@Composable
fun HeroesListPreview() {
    SuperheroesTheme {
        HeroesList(heroes = HeroesRepository.previewHeroes)
    }
}

@Preview(showBackground = true, name = "Dark Theme")
@Composable
fun SuperheroesAppDarkPreview() {
    SuperheroesTheme(darkTheme = true) {
        SuperheroesApp()
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 640)
@Composable
fun SuperheroesAppMobilePreview() {
    SuperheroesTheme {
        SuperheroesApp()
    }
}

@Preview(showBackground = true, widthDp = 800, heightDp = 400)
@Composable
fun SuperheroesAppTabletPreview() {
    SuperheroesTheme {
        SuperheroesApp()
    }
}