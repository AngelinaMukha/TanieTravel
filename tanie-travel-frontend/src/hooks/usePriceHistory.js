import {useEffect, useState} from 'react'
import {getPriceHistory} from '../api/offersApi.js'

export function usePriceHistory(offerId) {
    const [records, setRecords] = useState([])
    const [loading, setLoading] = useState(true)
    const [error, setError] = useState('')

    useEffect(() => {
        let ignore = false

        async function fetchHistory() {
            setLoading(true)
            setError('')
            setRecords([])

            try {
                const data = await getPriceHistory(offerId)
                if (!ignore) {
                    setRecords(data)
                }
            } catch (error) {
                if (!ignore) {
                    setError('Nie udało się załadować historii cen.')
                }
            } finally {
                if (!ignore) {
                    setLoading(false)
                }
            }
        }

        fetchHistory()

        return () => {
            ignore = true
        }
    }, [offerId])

    return {records, loading, error}
}