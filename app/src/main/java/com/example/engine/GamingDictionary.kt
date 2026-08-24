package com.example.engine

import com.example.data.model.GlossaryItem

object GamingDictionary {

    data class GameTermDefinition(
        val term: String,
        val meaningRu: String,
        val contextTag: String,
        val definition: String = ""
    )

    val defaultGlossaryItems = listOf(
        GlossaryItem(
            term = "Damage Per Second",
            abbreviation = "DPS / ДПС",
            category = "Механики и Бой",
            definitionEn = "The amount of damage dealt per second; also refers to damage-dealer roles.",
            definitionRu = "Показатель урона в секунду. Также обозначает класс персонажа, сфокусированного на нанесении максимального урона.",
            gameExample = "Our raid party needs at least 3 high DPS heroes to beat the enrage timer."
        ),
        GlossaryItem(
            term = "Area of Effect",
            abbreviation = "AoE / АоЕ",
            category = "Механики и Бой",
            definitionEn = "Spells or attacks that affect all targets within a specific radius.",
            definitionRu = "Урон или эффект по площади, задевающий сразу группу врагов.",
            gameExample = "Cast your AoE blizzard spell when monsters gather in the center."
        ),
        GlossaryItem(
            term = "Crowd Control",
            abbreviation = "CC / Контроль",
            category = "Механики и Бой",
            definitionEn = "Abilities that limit, stun, freeze, silence, or immobilize enemies.",
            definitionRu = "Способности контроля толпы: оглушение, заморозка, ослепление, замедление, сайленс.",
            gameExample = "Use hard CC on the enemy healer to prevent them from casting ultimate."
        ),
        GlossaryItem(
            term = "Tank / Meatshield",
            abbreviation = "Tank / Танк",
            category = "Роли и Классы",
            definitionEn = "A high-durability character specialized in absorbing damage and holding monster aggro.",
            definitionRu = "Защитный класс персонажа с огромным запасом здоровья и брони для удержания ударов врагов.",
            gameExample = "The tank must taunt the boss to keep the party safe."
        ),
        GlossaryItem(
            term = "Invulnerability Frames",
            abbreviation = "I-Frames / Фреймы",
            category = "Механики и Бой",
            definitionEn = "Specific animation frames during a dodge or roll where character cannot take damage.",
            definitionRu = "Кадры неуязвимости во время переката или рывка, когда персонаж игнорирует любой урон.",
            gameExample = "Time your dodge roll perfectly to use I-frames against the boss sweeping attack."
        ),
        GlossaryItem(
            term = "Aggro / Threat",
            abbreviation = "Aggro / Агро",
            category = "Механики и Бой",
            definitionEn = "Enemy AI hostility targeted at the player with the highest threat level.",
            definitionRu = "Внимание и враждебность монстра к конкретному игроку (обычно танку).",
            gameExample = "Wait for the tank to generate enough aggro before launching heavy attacks."
        ),
        GlossaryItem(
            term = "Cooldown / Recharge",
            abbreviation = "CD / КД / Кулдаун",
            category = "Механики и Бой",
            definitionEn = "The waiting time required before a skill, spell, or item can be used again.",
            definitionRu = "Кулдаун — время перезарядки способности перед повторным применением.",
            gameExample = "Ultimate skill CD is 45 seconds; equip CDR gear to reduce it."
        ),
        GlossaryItem(
            term = "Buff / Enhancement",
            abbreviation = "Buff / Бафф",
            category = "Баланс и Эффекты",
            definitionEn = "A positive status effect or stat increase, or balance upgrade by developers.",
            definitionRu = "Положительный эффект усиления характеристик персонажа или улучшение героя разработчиками в патче.",
            gameExample = "Support cast ATK buff on the carry before the fight."
        ),
        GlossaryItem(
            term = "Nerf / Weakening",
            abbreviation = "Nerf / Нерф",
            category = "Баланс и Эффекты",
            definitionEn = "Developer rebalancing to reduce the power or effectiveness of a character/weapon.",
            definitionRu = "Ослабление характеристик персонажа или оружия разработчиками ради баланса.",
            gameExample = "The developers nerfed the shotgun range in the latest update."
        ),
        GlossaryItem(
            term = "Pity System / Guarantee",
            abbreviation = "Pity / Гарант",
            category = "Экономика и Гача",
            definitionEn = "A mechanic in gacha games ensuring a guaranteed top-tier drop after X pulls.",
            definitionRu = "Система гаранта: гарантированное получение 5★ персонажа/предмета после заданного числа круток.",
            gameExample = "I am at 75 pulls into soft pity, saving the guarantee for the next banner."
        ),
        GlossaryItem(
            term = "Soft Pity",
            abbreviation = "Soft Pity / Мягкий гарант",
            category = "Экономика и Гача",
            definitionEn = "A threshold where the drop rate for high-rarity items exponentially increases.",
            definitionRu = "Мягкий гарант: диапазон круток (например 74+), в котором шанс выпадения 5★ резко возрастает.",
            gameExample = "Soft pity starts around pull 74, almost always giving a 5-star before 85."
        ),
        GlossaryItem(
            term = "Hard Pity",
            abbreviation = "Hard Pity / Жёсткий гарант",
            category = "Экономика и Гача",
            definitionEn = "The absolute maximum number of pulls required to guarantee the 5-star character.",
            definitionRu = "Жёсткий гарант: максимальное число круток (например 90 или 180), на котором 100% падает герой.",
            gameExample = "I had to go all the way to 90 hard pity to get the featured character."
        ),
        GlossaryItem(
            term = "Random Number Generator",
            abbreviation = "RNG / Рандом",
            category = "Сленг и Чат",
            definitionEn = "Algorithmic randomness governing drop rates, critical hits, and loot rolls.",
            definitionRu = "Рандом / генератор случайных чисел, определяющий выпадение лута и шансы крита.",
            gameExample = "Bad RNG on artifact substats gave me DEF instead of Crit Rate."
        ),
        GlossaryItem(
            term = "Loot & Drop",
            abbreviation = "Loot / Лут",
            category = "Предметы и Экономика",
            definitionEn = "Items, gold, or gear dropped by defeated enemies or found in chests.",
            definitionRu = "Добыча, выпадающая из поверженных врагов, сундуков или боссов.",
            gameExample = "Collect all the legendary loot after defeating the raid boss."
        ),
        GlossaryItem(
            term = "Raid / Dungeon",
            abbreviation = "Raid / Рейд",
            category = "Режимы и Активности",
            definitionEn = "A high-difficulty group dungeon encounter requiring team coordination.",
            definitionRu = "Сложное групповое испытание против одного или нескольких боссов для слаженной команды.",
            gameExample = "Our guild scheduled the 8-player mythic raid for tonight."
        ),
        GlossaryItem(
            term = "Poise / Stagger",
            abbreviation = "Poise / Стойкость",
            category = "Механики и Бой",
            definitionEn = "Resistance to being interrupted, staggered, or knocked down by enemy hits.",
            definitionRu = "Баланс и стойкость: параметр сопротивления прерыванию атак и сбиванию с ног.",
            gameExample = "Heavy armor gives high poise to prevent staggering during greatsword swings."
        ),
        GlossaryItem(
            term = "Critical Rate & Critical Damage",
            abbreviation = "Crit / Крит",
            category = "Характеристики (Stats)",
            definitionEn = "Chance to trigger a critical strike and multiplier of amplified damage.",
            definitionRu = "Шанс критического удара (Crit Rate) и множитель повышенного урона (Crit DMG).",
            gameExample = "Maintain a 1:2 ratio between Crit Rate (70%) and Crit DMG (140%)."
        ),
        GlossaryItem(
            term = "Health Points / Hit Points",
            abbreviation = "HP / Здоровье",
            category = "Характеристики (Stats)",
            definitionEn = "Amount of health remaining before character is defeated.",
            definitionRu = "Очки здоровья — запас жизни персонажа.",
            gameExample = "Use a potion when HP falls below 30%."
        ),
        GlossaryItem(
            term = "Mana Points / Magic Points",
            abbreviation = "MP / Мана",
            category = "Характеристики (Stats)",
            definitionEn = "Resource spent to cast spells and activate abilities.",
            definitionRu = "Очки маны — магическая энергия для заклинаний и способностей.",
            gameExample = "Mages need high MP regen to sustain continuous spellcasting."
        ),
        GlossaryItem(
            term = "Experience Points",
            abbreviation = "EXP / XP / Опыт",
            category = "Характеристики (Stats)",
            definitionEn = "Points earned to level up a character, weapon, or account rank.",
            definitionRu = "Очки опыта для прокачки уровня персонажа или экипировки.",
            gameExample = "Farm EXP books in daily dungeons to level up your team."
        ),
        GlossaryItem(
            term = "Ultimate Ability",
            abbreviation = "Ult / Ульта",
            category = "Способности",
            definitionEn = "The most powerful signature ability of a character, requiring energy to charge.",
            definitionRu = "Ультимативный навык — самая мощная способность персонажа.",
            gameExample = "Save your ult for the boss stagger phase to burst maximum damage."
        )
    )

    // Complete Gaming terms map for auto-detection and badge display
    val gamingTermsMap = mapOf(
        "dps" to GameTermDefinition("DPS", "Урон в секунду (Damage Per Second) / ДД-роль", "Бой", "Показатель урона в секунду или класс бойца."),
        "aoe" to GameTermDefinition("AoE", "Урон по площади (Area of Effect)", "Бой", "Атаки и заклинания, задевающие область."),
        "cc" to GameTermDefinition("CC", "Контроль толпы / Оглушение (Crowd Control)", "Бой", "Способности обездвиживания, оглушения, замедления."),
        "tank" to GameTermDefinition("Tank", "Танк (Защитник отряда)", "Роль", "Персонаж с высоким здоровьем и защитой."),
        "i-frames" to GameTermDefinition("I-Frames", "Кадры неуязвимости при перекате", "Action", "Момент анимации, когда персонаж не получает урона."),
        "iframes" to GameTermDefinition("I-Frames", "Кадры неуязвимости при уклонении", "Action", "Неуязвимость в движении."),
        "dot" to GameTermDefinition("DoT", "Периодический урон (Damage over Time)", "Бой", "Эффекты яда, горения, кровотечения."),
        "cd" to GameTermDefinition("CD / Cooldown", "Кулдаун (Время перезарядки)", "Способности", "Ожидание повторного использования навыка."),
        "cooldown" to GameTermDefinition("Cooldown", "Перезарядка способности", "Способности", "Таймер отката навыка."),
        "buff" to GameTermDefinition("Buff", "Бафф (Усиление)", "Баланс", "Положительный эффект усиления характеристик."),
        "nerf" to GameTermDefinition("Nerf", "Нерф (Ослабление)", "Баланс", "Снижение эффективности элемента разработчиками."),
        "crit" to GameTermDefinition("Crit", "Критический удар", "Характеристики", "Удар с повышенным уроном."),
        "crit rate" to GameTermDefinition("Crit Rate", "Шанс критического удара", "Характеристики", "Вероятность нанести крит."),
        "crit dmg" to GameTermDefinition("Crit DMG", "Критический урон", "Характеристики", "Множитель критического урона."),
        "pity" to GameTermDefinition("Pity", "Гарант получения в гаче", "Гача", "Гарантированный дроп после определенного числа круток."),
        "soft pity" to GameTermDefinition("Soft Pity", "Мягкий гарант (повышенный шанс)", "Гача", "Увеличение шанса на 5★ перед максимумом."),
        "hard pity" to GameTermDefinition("Hard Pity", "Жёсткий гарант (100% выпадение)", "Гача", "Точный порог 100% получения героя."),
        "banner" to GameTermDefinition("Banner", "Баннер призыва / Молитв", "Гача", "Событие призыва персонажей или оружия."),
        "gacha" to GameTermDefinition("Gacha", "Гача-система", "Гача", "Механика случайного призыва героев/предметов."),
        "aggro" to GameTermDefinition("Aggro", "Агро (Враждебность врага)", "MMO", "Привлечение внимания монстра на себя."),
        "poise" to GameTermDefinition("Poise", "Баланс / Стойкость к ударам", "Механика", "Сопротивление сбиванию с ног и прерыванию."),
        "stamina" to GameTermDefinition("Stamina / Resin", "Выносливость / Энергия", "Экономика", "Ресурс для фарма данжей и боссов."),
        "resin" to GameTermDefinition("Resin", "Смола / Энергия", "Гача", "Ежедневная энергия для наград."),
        "ult" to GameTermDefinition("Ult / Ultimate", "Ульта (Ультимативный навык)", "Способности", "Главный супернавык героя."),
        "ultimate" to GameTermDefinition("Ultimate", "Ультимативная способность", "Способности", "Мощнейший навык персонажа."),
        "rng" to GameTermDefinition("RNG", "Рандом (Генератор случайных чисел)", "Лут", "Случайность выпадения предметов и статов."),
        "loot" to GameTermDefinition("Loot", "Лут (Добыча / Трофеи)", "Лут", "Награды и предметы с врагов."),
        "drop rate" to GameTermDefinition("Drop Rate", "Шанс выпадения дропа", "Лут", "Процент вероятности получения предмета."),
        "raid" to GameTermDefinition("Raid", "Рейд (Командный поход)", "MMO", "Сложное испытание для группы игроков."),
        "boss" to GameTermDefinition("Boss", "Босс", "MMO", "Главный сильный противник подземелья или локации."),
        "guild" to GameTermDefinition("Guild", "Гильдия / Клан", "Сообщество", "Игровое объединение игроков."),
        "quest" to GameTermDefinition("Quest", "Квест / Задание", "RPG", "Игровое поручение или сюжетная миссия."),
        "hp" to GameTermDefinition("HP", "Очки здоровья (Health Points)", "Характеристики", "Запас здоровья персонажа."),
        "mp" to GameTermDefinition("MP", "Очки маны (Mana Points)", "Характеристики", "Запас магической энергии."),
        "exp" to GameTermDefinition("EXP / XP", "Опыт (Experience)", "Прокачка", "Очки для повышения уровня."),
        "atk" to GameTermDefinition("ATK", "Атака / Сила атаки", "Характеристики", "Базовый показатель наносимого урона."),
        "def" to GameTermDefinition("DEF", "Защита / Броня", "Характеристики", "Показатель снижения входящего урона."),
        "mob" to GameTermDefinition("Mob", "Моб (Рядовой монстр)", "MMO", "Обычный враг в локации."),
        "farming" to GameTermDefinition("Farming", "Фарм (Сбор ресурсов)", "Геймплей", "Повторяющаяся добыча материалов и опыта."),
        "grinding" to GameTermDefinition("Grinding", "Гринд (Длительная прокачка)", "Геймплей", "Монотонное истребление врагов ради уровня.")
    )

    // Machine translation fixes: when generic translation translates gamer jargon incorrectly
    private val machineTranslationFixes = listOf(
        // Pity system fixes
        Pair(Regex("(?i)\\b(жалость|сострадание|жалости)\\b"), "гарант (Pity)"),
        Pair(Regex("(?i)\\bмягк(?:ая|ой|ую)?\\s+жалость\\b"), "мягкий гарант (Soft Pity)"),
        Pair(Regex("(?i)\\bжестк(?:ая|ой|ую)?\\s+жалость\\b"), "жёсткий гарант (Hard Pity)"),
        
        // I-Frames fixes
        Pair(Regex("(?i)\\bкадры\\s+непобедимости\\b"), "кадры неуязвимости (I-Frames)"),
        Pair(Regex("(?i)\\bфреймы\\s+непобедимости\\b"), "фреймы неуязвимости (I-Frames)"),
        Pair(Regex("(?i)\\bi-кадры\\b"), "фреймы неуязвимости (I-Frames)"),

        // CC & AoE fixes
        Pair(Regex("(?i)\\bконтроль\\s+толпы\\b"), "контроль толпы (CC)"),
        Pair(Regex("(?i)\\bзона\\s+поражения\\b"), "зона поражения (AoE)"),
        Pair(Regex("(?i)\\bурон\\s+по\\s+площади\\b"), "урон по площади (AoE)"),

        // Cooldown & Stats fixes
        Pair(Regex("(?i)\\bвремя\\s+восстановления\\s+навыка\\b"), "перезарядка навыка (КД)"),
        Pair(Regex("(?i)\\bвремя\\s+восстановления\\b"), "время перезарядки (CD)"),
        Pair(Regex("(?i)\\bскорость\\s+крита\\b"), "шанс крита (Crit Rate)"),
        Pair(Regex("(?i)\\bкрит(?:ический)?\\s+урон\\b"), "крит. урон (Crit DMG)"),
        Pair(Regex("(?i)\\bочки\\s+жизни\\b"), "HP (Очки здоровья)"),
        Pair(Regex("(?i)\\bочки\\s+здоровья\\b"), "HP (Здоровье)"),
        Pair(Regex("(?i)\\bочки\\s+маны\\b"), "MP (Мана)"),
        Pair(Regex("(?i)\\bочки\\s+опыта\\b"), "EXP (Опыт)"),
        Pair(Regex("(?i)\\bсила\\s+атаки\\b"), "ATK (Сила атаки)"),
        Pair(Regex("(?i)\\bочки\\s+защиты\\b"), "DEF (Защита)"),

        // Poise / Stagger
        Pair(Regex("(?i)\\bсамообладание\\b"), "баланс / стойкость (Poise)"),
        Pair(Regex("(?i)\\bравновесие\\b"), "баланс (Poise)"),

        // Tanks & DPS
        Pair(Regex("(?i)\\bдилер\\s+урона\\b"), "дамагер / ДД (DPS)"),
        Pair(Regex("(?i)\\bнаносящий\\s+урон\\b"), "наносящий урон (DPS)"),
        Pair(Regex("(?i)\\bурон\\s+в\\s+секунду\\b"), "урон в секунду (DPS)"),

        // Raids & Drops
        Pair(Regex("(?i)\\bнабег\\b"), "рейд"),
        Pair(Regex("(?i)\\bкапли\\b"), "дроп / лут")
    )

    fun findGameTermsInText(text: String): List<GameTermDefinition> {
        val lower = text.lowercase()
        val found = mutableListOf<GameTermDefinition>()
        val seenTerms = mutableSetOf<String>()

        for ((key, def) in gamingTermsMap) {
            val regex = Regex("\\b${Regex.escape(key)}\\b", RegexOption.IGNORE_CASE)
            if (regex.containsMatchIn(lower)) {
                if (seenTerms.add(def.term)) {
                    found.add(def)
                }
            }
        }
        return found
    }

    /**
     * Post-processes ML Kit translated text to fix machine translation inaccuracies
     * and adapt generic words into true gaming vernacular.
     */
    fun polishGamingTranslation(translatedText: String): String {
        var polished = translatedText
        for ((pattern, replacement) in machineTranslationFixes) {
            polished = pattern.replace(polished, replacement)
        }
        return polished
    }
}
