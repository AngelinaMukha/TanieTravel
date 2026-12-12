import {useEffect, useState} from 'react'
import {createTravelRequest, getTravelRequests} from '../api/travelRequestsApi.js'

export function useTravelRequests(userId) {
    const [requests, setRequests] = useState([])
    const [loading, setLoading] = useState(true)
    const [error, setError] = useState('')

    useEffect(() => {
        let ignore = false

        async function fetchRequests() {
            setLoading(true)
            setError('')

            try {
                const data = await getTravelRequests(userId)

                if (!ignore) {
                    setRequests(data)
                }
            } catch {
                if (!ignore) {
                    setError('Nie udało się pobrać zapytań')
                }
            } finally {
                if (!ignore) {
                    setLoading(false)
                }
            }
        }

        fetchRequests()

        return () => {
            ignore = true
        }
    }, [userId])

    async function createRequest(form) {
        const newRequest = await createTravelRequest(userId, form)
        setRequests(previous => [newRequest, ...previous])

        return newRequest;
    }

    return {requests, loading, error, createRequest}
}