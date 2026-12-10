package com.footballaipro.app.data.model

data class ScoreProbability(
    val score: String,
    val probability: Double
)

data class OddsInput(
    val homeWin: Double? = null,
    val draw: Double? = null,
    val awayWin: Double? = null,
    val htHomeWin: Double? = null,
    val htDraw: Double? = null,
    val htAwayWin: Double? = null,
    val over25: Double? = null,
    val under25: Double? = null,
    val over35: Double? = null,
    val under35: Double? = null,
    val bttsYes: Double? = null,
    val bttsNo: Double? = null,
    val htOver05: Double? = null,
    val htOver15: Double? = null,
    val customMarketName: String = "",
    val customOdd: Double? = null
)

data class TeamStatsSummary(
    val teamId: Int,
    val teamName: String,
    val last5Form: String,
    val last10Form: String,
    val last5GoalsFor: Double,
    val last5GoalsAgainst: Double,
    val last10GoalsFor: Double,
    val last10GoalsAgainst: Double,
    val venueGoalsForAvg: Double,
    val venueGoalsAgainstAvg: Double,
    val htScoredAvg: Double,
    val htConcededAvg: Double,
    val injuriesCount: Int,
    val missingDataNotes: List<String> = emptyList()
)

data class AnalysisResult(
    val homeTeam: String,
    val awayTeam: String,
    val matchDate: String,
    val matchStatusText: String,
    val h2hSummary: String,
    val bestHtScore: String,
    val bestFtScore: String,
    val top5Scores: List<ScoreProbability>,
    val bttsYesPct: Double,
    val bttsNoPct: Double,
    val over25Pct: Double,
    val under25Pct: Double,
    val over35Pct: Double,
    val under35Pct: Double,
    val htOver05Pct: Double,
    val htOver15Pct: Double,
    val homeWinPct: Double,
    val drawPct: Double,
    val awayWinPct: Double,
    val oddsImpliedHomePct: Double?,
    val oddsImpliedDrawPct: Double?,
    val oddsImpliedAwayPct: Double?,
    val valueNote: String,
    val confidenceLevel: String,
    val dataWarnings: List<String>
)

data class FixtureCandidate(
    val fixtureId: Int,
    val dateText: String,
    val statusText: String,
    val leagueName: String,
    val homeId: Int,
    val homeName: String,
    val awayId: Int,
    val awayName: String,
    val homeGoals: Int? = null,
    val awayGoals: Int? = null
)
