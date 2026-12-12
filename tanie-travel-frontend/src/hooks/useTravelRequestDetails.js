import {useEffect, useState} from 'react'
import {getRecommendedOffers, getTravelRequest} from '../api/travelRequestsApi.js'

export function useTravelRequestDetails(userId, requestId) {
    const [request, setRequest] = useState(null)
    const [offers, setOffers] = useState([])
    const [loading, setLoading] = useState(true)
    const [error, setError] = useState('')

    useEffect(() => {
        let ignore = false

        async function fetchDetails() {
            setLoading(true)
            setError('')
            setRequest(null)
            setOffers([])

            try {
                const [requestData, offersData] =
                    await Promise.all([getTravelRequest(userId, requestId), getRecommendedOffers(userId, requestId)])

                if (!ignore) {
                    setRequest(requestData)
                    setOffers(offersData)
                }
            } catch {
                if (!ignore) {
                    setError('Nie udało się pobrać szczegółów zapytania.')
                }
            } finally {
                if (!ignore) {
                    setLoading(false)
                }
            }
        }

        fetchDetails()

        return () => {
            ignore = true
        }
    }, [userId, requestId])

    return {request, offers, loading, error}
}