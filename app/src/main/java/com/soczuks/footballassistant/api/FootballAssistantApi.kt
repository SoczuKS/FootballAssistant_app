package com.soczuks.footballassistant.api

import com.soczuks.footballassistant.api.model.AppRelease
import com.soczuks.footballassistant.api.model.request.auth.ChangeEmailRequest
import com.soczuks.footballassistant.api.model.request.auth.ChangePasswordRequest
import com.soczuks.footballassistant.api.model.request.auth.ChangeUserDataRequest
import com.soczuks.footballassistant.api.model.request.auth.LoginRequest
import com.soczuks.footballassistant.api.model.request.auth.RegisterRequest
import com.soczuks.footballassistant.api.model.request.competition.CompetitionAddRequest
import com.soczuks.footballassistant.api.model.request.competition.CompetitionItemAssignmentRequest
import com.soczuks.footballassistant.api.model.request.item.ItemAddRequest
import com.soczuks.footballassistant.api.model.request.match.MatchAddRequest
import com.soczuks.footballassistant.api.model.request.match.MatchItemCheckInRequest
import com.soczuks.footballassistant.api.model.request.match.MatchUpdateRequest
import com.soczuks.footballassistant.api.model.request.team.TeamAddRequest
import com.soczuks.footballassistant.api.model.response.CompetitionsResponse
import com.soczuks.footballassistant.api.model.response.ItemsResponse
import com.soczuks.footballassistant.api.model.response.LoginResponse
import com.soczuks.footballassistant.api.model.response.MatchesResponse
import com.soczuks.footballassistant.api.model.response.MessageResponse
import com.soczuks.footballassistant.api.model.response.TeamsResponse
import com.soczuks.footballassistant.api.model.response.UserProfileResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface FootballAssistantApi {
    @POST("auth/register")
    suspend fun register(@Body request: RegisterRequest): Response<MessageResponse>

    @POST("auth/login")
    suspend fun login(@Body request: LoginRequest): Response<LoginResponse>

    @GET("auth/me")
    suspend fun getCurrentUser(): Response<UserProfileResponse>

    @POST("auth/change_email")
    suspend fun changeEmail(@Body request: ChangeEmailRequest): Response<MessageResponse>

    @POST("auth/change_password")
    suspend fun changePassword(@Body request: ChangePasswordRequest): Response<MessageResponse>

    @POST("auth/change_user_data")
    suspend fun changeUserData(@Body request: ChangeUserDataRequest): Response<MessageResponse>

    @POST("auth/logout")
    suspend fun logout(): Response<MessageResponse>

    @GET("app/latest")
    suspend fun getLatestAppRelease(): Response<AppRelease>

    @GET("competition")
    suspend fun getCompetitions(): Response<CompetitionsResponse>

    @POST("competition/add")
    suspend fun addCompetition(@Body request: CompetitionAddRequest): Response<MessageResponse>

    @POST("competition/assign_item")
    suspend fun assignItemToCompetition(@Body request: CompetitionItemAssignmentRequest): Response<MessageResponse>

    @GET("item")
    suspend fun getItems(): Response<ItemsResponse>

    @POST("item/add")
    suspend fun addItem(@Body request: ItemAddRequest): Response<MessageResponse>

    @DELETE("item/{itemId}")
    suspend fun deleteItem(@Path("itemId") itemId: Int): Response<MessageResponse>

    @GET("team")
    suspend fun getTeams(): Response<TeamsResponse>

    @POST("team/add")
    suspend fun addTeam(@Body request: TeamAddRequest): Response<MessageResponse>

    @PUT("team/{teamId}/join")
    suspend fun joinTeam(@Path("teamId") teamId: Int): Response<MessageResponse>

    @DELETE("team/{teamId}/leave")
    suspend fun leaveTeam(@Path("teamId") teamId: Int): Response<MessageResponse>

    @GET("match")
    suspend fun getMatches(): Response<MatchesResponse>

    @POST("match/add")
    suspend fun addMatch(@Body request: MatchAddRequest): Response<MessageResponse>

    @POST("match/check_in_item")
    suspend fun checkInItemForMatch(@Body request: MatchItemCheckInRequest): Response<MessageResponse>

    @PATCH("match/update")
    suspend fun updateMatch(@Body request: MatchUpdateRequest): Response<MessageResponse>
}
