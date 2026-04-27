package com.wachira.firebasebackend.models

import com.google.gson.annotations.SerializedName

data class FootballResponse(
    @SerializedName("matches") val matches: List<Match>?
)

data class TeamResponse(
    @SerializedName("id") val id: Int,
    @SerializedName("name") val name: String,
    @SerializedName("crest") val crest: String,
    @SerializedName("venue") val venue: String,
    @SerializedName("runningCompetitions") val runningCompetitions: List<Competition>?,
    @SerializedName("coach") val coach: Coach?,
    @SerializedName("squad") val squad: List<SquadMember>?
)

data class StandingResponse(
    @SerializedName("standings") val standings: List<Standing>?
)

data class Standing(
    @SerializedName("table") val table: List<TableEntry>
)

data class TableEntry(
    @SerializedName("position") val position: Int,
    @SerializedName("team") val team: Team,
    @SerializedName("playedGames") val playedGames: Int,
    @SerializedName("form") val form: String?,
    @SerializedName("points") val points: Int
)

data class Competition(
    @SerializedName("name") val name: String
)

data class Coach(
    @SerializedName("name") val name: String
)

data class SquadMember(
    @SerializedName("name") val name: String,
    @SerializedName("position") val position: String?
)

data class Match(
    @SerializedName("id") val id: Int,
    @SerializedName("utcDate") val utcDate: String,
    @SerializedName("status") val status: String,
    @SerializedName("homeTeam") val homeTeam: Team,
    @SerializedName("awayTeam") val awayTeam: Team,
    @SerializedName("score") val score: Score,
    @SerializedName("competition") val competition: Competition?
)

data class Team(
    @SerializedName("id") val id: Int,
    @SerializedName("name") val name: String,
    @SerializedName("crest") val crest: String
)

data class Score(
    @SerializedName("fullTime") val fullTime: FullTime
)

data class FullTime(
    @SerializedName("home") val home: Int?,
    @SerializedName("away") val away: Int?
)
