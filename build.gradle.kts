import com.runemate.game.api.bot.data.Category
import com.runemate.game.api.bot.data.FeatureType
import java.time.Duration
import java.net.URL

fun getLatestApiVersion(): String {
    val url = "https://gitlab.com/api/v4/projects/32972353/packages/maven/com/runemate/runemate-game-api/maven-metadata.xml"
    val content = URL(url).readText()
    return content.substringAfter("<latest>").substringBefore("</latest>")
}

fun getLatestClientVersion(): String {
    val url = "https://gitlab.com/api/v4/projects/10471880/packages/maven/com/runemate/runemate-client/maven-metadata.xml"
    val content = URL(url).readText()
    return content.substringAfter("<latest>").substringBefore("</latest>")
}

plugins {
    id("java")
    id("com.runemate") version "1.5.0"
}

group = "com.runemate.dailywoes"
version = "1.0-SNAPSHOT"

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(17))
    }
}

dependencies {
    implementation("org.projectlombok:lombok:1.18.26")
}


runemate {
    devMode = true
    autoLogin = true
    apiVersion = getLatestApiVersion()
    clientVersion = getLatestClientVersion()
    submissionToken = "rmp_znywv8AJ17yh51t0H5UwiuLUenMt1h34fTqP"
    val botVersion = "3.0.2"

    manifests {
        create("Daily's Slayer AIO Beta") {
//            skip = false
//            hidden = false
            skip = true
            hidden = true
            mainClass = "com.runemate.dailywoes.scripts.DailySlayer"
            tagline = "For ANY slayer and bossing needs."
            description = "For ANY slayer and bossing needs."
            version = botVersion
            internalId = "SlayerBossingAIO"

            categories(Category.SLAYER, Category.BOSSING, Category.COMBAT)
            tags("Combat", "Bossing", "Boss", "Slayer", "Task", "Fighting",
                "Duradel", "Konar", "Konar quo Maten", "Nieve", "Steve",
                "Kalphite Queen",
                "Vorkath", "Dragon", "Vork",
                "Grotesque Guardians", "Gargoyle",
                "Cave Kraken", "Kraken",
                "Thermy", "Thermonuclear Smoke Devil", "Smoke Devil",
                "Alchemical Hydra", "Hydra", "Ironman", "Iron"
            )
            resources {
                include("images/")
            }
            obfuscation {
                exclude { "com.runemate.dailywoes.aiobot.Data.*" }
                exclude { "com.runemate.dailywoes.aiobot.UI.*" }
            }
            features {
                optional(FeatureType.DIRECT_INPUT)
            }
            variants { variant("Dailys Slayer AIO", 0.10) }
            trial {
                window = Duration.ofDays(7)
                allowance = Duration.ofHours(2)
            }
        }
        create("Daily's Chambers") {
            skip = true
            hidden = true
            mainClass = "com.runemate.dailywoes.scripts.DailyChambers"
            tagline = "..."
            description = "..."
            version = botVersion
            internalId = "DailysChambers"

            categories(Category.SLAYER, Category.BOSSING, Category.COMBAT)
            tags("Combat", "Bossing", "Boss", "Slayer", "Task", "Fighting",
                "Duradel", "Konar", "Konar quo Maten", "Nieve", "Steve",
                "Kalphite Queen",
                "Vorkath", "Dragon", "Vork",
                "Grotesque Guardians", "Gargoyle",
                "Cave Kraken", "Kraken",
                "Thermy", "Thermonuclear Smoke Devil", "Smoke Devil",
                "Alchemical Hydra", "Hydra", "Ironman", "Iron"
            )
            resources {
                include("images/")
            }
            obfuscation {
                exclude { "com.runemate.dailywoes.aiobot.Data.*" }
                exclude { "com.runemate.dailywoes.aiobot.UI.*" }
            }
            features {
                optional(FeatureType.DIRECT_INPUT)
            }
            variants { variant("Dailys Chambers", 10.00) }
            trial {
                window = Duration.ofDays(7)
                allowance = Duration.ofHours(10)
            }
        }
        create("Daily's Fever Spiders") {
//            skip = false
//            hidden = false
            skip = true
            hidden = true
            mainClass = "com.runemate.dailywoes.scripts.DailyFeverSpiders"
            tagline = "Crush Fever Spiders with any gear!"
            description = "Crush Fever Spiders with any gear!"
            version = botVersion
            internalId = "DailysFeverSpiders"

            categories(Category.COMBAT, Category.SLAYER)
            tags("Combat", "Slayer", "Task", "Fighting", "Fever Spiders", "Herblore", "Herbs",
                "Duradel", "Konar", "Konar quo Maten", "Nieve", "Steve", "Ironman", "Iron"
            )
            resources {
                include("images/")
            }
            obfuscation {
                exclude { "com.runemate.dailywoes.aiobot.Data.*" }
                exclude { "com.runemate.dailywoes.aiobot.UI.*" }
            }
            features {
                optional(FeatureType.DIRECT_INPUT)
            }
            variants { variant("Dailys Fever Spiders", 0.05) }
            trial {
                window = Duration.ofDays(7)
                allowance = Duration.ofHours(2)
            }
        }
        create("Daily's Grotesque Guardians") {
            skip = false
            hidden = false
//            skip = true
//            hidden = true
            mainClass = "com.runemate.dailywoes.scripts.DailyGrotesqueGuardians"
            tagline = "Crush the Guardians with any gear!"
            description = "Crush the Guardians with any gear!"
            version = botVersion
            internalId = "DailysGrotesqueGuardians"

            categories(Category.SLAYER, Category.BOSSING, Category.COMBAT)
            tags("Combat", "Bossing", "Boss", "Slayer", "Task", "Fighting",
                "Duradel", "Konar", "Konar quo Maten", "Nieve", "Steve",
                "Grotesque Guardians", "Gargoyle", "Ironman", "Iron"
            )
            resources {
                include("images/")
            }
            obfuscation {
                exclude { "com.runemate.dailywoes.aiobot.Data.*" }
                exclude { "com.runemate.dailywoes.aiobot.UI.*" }
            }
            features {
                optional(FeatureType.DIRECT_INPUT)
            }
            variants { variant("Dailys Grotesque Guardians", 0.10) }
            trial {
                window = Duration.ofDays(7)
                allowance = Duration.ofHours(4)
            }
        }

        create("Daily's Vorkath") {
            //skip = false
            //hidden = false
            skip = true
            hidden = true
            mainClass = "com.runemate.dailywoes.scripts.DailyVorkath"
            tagline = "Crush Vorkath with any gear!"
            description = "Crush Vorkath with any gear!"
            version = botVersion
            internalId = "DailysVorkath"

            categories(Category.SLAYER, Category.BOSSING, Category.COMBAT)
            tags("Combat", "Bossing", "Boss", "Slayer", "Task", "Fighting",
                "Duradel", "Konar", "Konar quo Maten", "Nieve", "Steve",
                "Vorky", "Vorkath", "Dragon", "Blue Dragon", "Ironman", "Iron"
            )
            resources {
                include("images/")
            }
            obfuscation {
                exclude { "com.runemate.dailywoes.aiobot.Data.*" }
                exclude { "com.runemate.dailywoes.aiobot.UI.*" }
            }
            features {
                optional(FeatureType.DIRECT_INPUT)
            }
            variants { variant("Dailys Vorkath", 0.10) }
            trial {
                window = Duration.ofDays(7)
                allowance = Duration.ofHours(2)
            }
        }
        create("Daily's Fight Caves Prayer Helper") {
            //skip = false
            //hidden = false
            skip = true
            hidden = true
            mainClass = "com.runemate.dailywoes.scripts.DailyFightCaves"
            tagline = "Crush the Fight Caves!"
            description = "Crush the Fight Caves!"
            version = botVersion
            internalId = "DailysFightCaves"

            categories(Category.SLAYER, Category.BOSSING, Category.COMBAT)
            tags("Combat", "Bossing", "Boss", "Slayer", "Task", "Fighting",
                "Duradel", "Konar", "Konar quo Maten", "Nieve", "Steve",
                "Ironman", "Iron", "Fight Caves", "Jad", "Tztok Jad",
                "Fire Cape",
            )
            resources {
                include("images/")
            }
            obfuscation {
                exclude { "com.runemate.dailywoes.aiobot.Data.*" }
                exclude { "com.runemate.dailywoes.aiobot.UI.*" }
            }
            features {
                optional(FeatureType.DIRECT_INPUT)
            }
            variants {
                variant("Prayer Helper Trial", 0.00)
                //variant("Dailys Fight Caves Trial", 0.00)
                variant("Prayer Helper", 0.20)
                variant("Dailys Fight Caves", 0.50)
            }
        }
        create("Daily's Inferno Prayer Helper") {
            skip = false
            hidden = false
//            skip = true
//            hidden = true
            mainClass = "com.runemate.dailywoes.scripts.DailyInferno"
            tagline = "Crush The Inferno!"
            description = "Crush The Inferno!"
            version = botVersion
            internalId = "DailysInferno"

            categories(Category.SLAYER, Category.BOSSING, Category.COMBAT)
            tags("Combat", "Bossing", "Boss", "Slayer", "Task", "Fighting",
                "Duradel", "Konar", "Konar quo Maten", "Nieve", "Steve",
                "Ironman", "Iron", "Inferno", "Jad", "Tztok Jad",
            )
            resources {
                include("images/")
            }
            obfuscation {
                exclude { "com.runemate.dailywoes.aiobot.Data.*" }
                exclude { "com.runemate.dailywoes.aiobot.UI.*" }
            }
            features {
                optional(FeatureType.DIRECT_INPUT)
            }
            variants {
                variant("Prayer Helper Trial", 0.00)
                //variant("DailysInfernoTrial", 0.00)
                variant("Prayer Helper", 0.50)
                variant("Dailys Inferno", 10.00)
            }
        }
        create("Daily's Jad Challenges Prayer Helper") {
            //skip = false
            //hidden = false
            skip = true
            hidden = true
            mainClass = "com.runemate.dailywoes.scripts.DailyJadChallenges"
            tagline = "Crush the Jad Challenges!"
            description = "Crush the Jad Challenges!"
            version = botVersion
            internalId = "DailysJadChallenges"

            categories(Category.SLAYER, Category.BOSSING, Category.COMBAT)
            tags("Combat", "Bossing", "Boss", "Slayer", "Task", "Fighting",
                "Fire Cape", "Jad", "Tztok Jad", "Fight Caves", "Ironman", "Iron"
            )
            resources {
                include("images/")
            }
            obfuscation {
                exclude { "com.runemate.dailywoes.aiobot.Data.*" }
                exclude { "com.runemate.dailywoes.aiobot.UI.*" }
            }
            features {
                optional(FeatureType.DIRECT_INPUT)
            }
            variants {
                variant("Prayer Helper", 0.10)
                //variant("Dailys Jad Challenges", 0.25)
            }
        }
    }
}

tasks.runClient {
    dependsOn(tasks.jar)
}