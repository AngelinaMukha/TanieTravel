import {getJson, postJson} from './http.js'

export function getTravelRequests(userId) {
    return getJson(`/api/travel-requests?userId=${userId}`)
}

export function createTravelRequest(userId, request) {
    return postJson(`/api/travel-requests?userId=${userId}`, request)
}

export function getTravelRequest(userId, requestId) {
    return getJson(`/api/travel-requests/${requestId}?userId=${userId}`)
}

export function getRecommendedOffers(userId, requestId) {
    return getJson(`/api/travel-requests/${requestId}/offers?userId=${userId}`)
}