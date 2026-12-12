import {getJson} from './http.js'
import {OFFERS_PAGE_SIZE} from '../config/appConfig.js'

function appendIfPresent(params, name, value) {
    if (value !== '' && value !== null && value !== undefined) {
        params.set(name, value)
    }
}

export function getOffers(filters = {}, page = 0) {
    const params = new URLSearchParams()

    appendIfPresent(params, 'departureCityId', filters.departureCityId)

    appendIfPresent(params, 'destinationId', filters.destinationId)

    appendIfPresent(params, 'departureFrom', filters.departureFrom)

    appendIfPresent(params, 'departureTo', filters.departureTo)

    appendIfPresent(params, 'nights', filters.nights)

    appendIfPresent(params, 'adults', filters.adults)

    appendIfPresent(params, 'children', filters.children)

    params.set('page', page)
    params.set('size', OFFERS_PAGE_SIZE)

    return getJson(`/api/offers?${params.toString()}`)
}

export function getHotOffers() {
    return getJson('/api/offers/hot')
}

export function getOfferDetails(offerId) {
    return getJson(`/api/offers/${offerId}`)
}

export function getPriceHistory(offerId) {
    return getJson(`/api/offers/${offerId}/price-history`)
}