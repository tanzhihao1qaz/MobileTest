package com.example.mobiletest.data.service

import com.example.mobiletest.model.dto.BookResponse
import com.example.mobiletest.model.entity.Book
import com.example.mobiletest.util.JsonUtil
import kotlinx.coroutines.delay
import kotlinx.serialization.json.Json

class MockBookService : BookService {
    override suspend fun getBook(): BookResponse {
        // 模拟网络延迟
        delay(800)
        val json = "{\"shipReference\":\"ABCDEF\",\"shipToken\":\"AAAABBBCCCCDDD\",\"canIssueTicketChecking\":false,\"expiryTime\":\"1722409261\",\"duration\":2430,\"segments\":[{\"id\":1,\"originAndDestinationPair\":{\"destination\":{\"code\":\"BBB\",\"displayName\":\"BBB DisplayName\",\"url\":\"www.ship.com\"},\"destinationCity\":\"BBB City\",\"origin\":{\"code\":\"AAA\",\"displayName\":\"AAA DisplayName\",\"url\":\"www.ship.com\"},\"originCity\":\"AAA City\"}},{\"id\":2,\"originAndDestinationPair\":{\"destination\":{\"code\":\"CCC\",\"displayName\":\"CCC DisplayName\",\"url\":\"www.ship.com\"},\"destinationCity\":\"CCC\",\"origin\":{\"code\":\"BBB\",\"displayName\":\"BBB DisplayName\",\"url\":\"www.ship.com\"},\"originCity\":\"BBB City\"}}]}"
        return JsonUtil.json.decodeFromString(json)
    }
}