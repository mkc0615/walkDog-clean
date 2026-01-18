package io.mine.walkdog.application.user.query

class SearchUserQuery(
    val searchTerm: String,
    val page: Int = 0,
    val size: Int = 20,
)
