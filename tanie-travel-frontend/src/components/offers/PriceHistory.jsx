import {CartesianGrid, Line, LineChart, ResponsiveContainer, Tooltip, XAxis, YAxis} from 'recharts'
import {usePriceHistory} from '../../hooks/usePriceHistory.js'
import {formatDate, formatPrice} from '../../utils/formatters.js'
import '../../styles/price-history.css'

function PriceHistory({offer}) {
    const {records, loading, error} = usePriceHistory(offer.id)

    if (loading) {
        return <p>Ładowanie historii cen...</p>
    }

    if (error) {
        return <p className="error-message">{error}</p>
    }

    if (records.length === 0) {
        return <p>Brak historii cen dla tej oferty.</p>
    }

    const chartData = records.map(record => ({
        ...record,
        timestamp: Date.parse(record.departureDate),
        price: Number(record.price)
    }))

    const prices = chartData.map(record => record.price)
    const minPrice = Math.min(...prices)
    const avgPrice = prices.reduce((sum, price) => sum + price, 0) / prices.length

    function formatTimestamp(timestamp) {
        return new Date(timestamp).toLocaleDateString('pl-PL', {
            day: '2-digit', month: '2-digit', year: '2-digit', timeZone: 'UTC'
        })
    }

    function renderTooltip({active, payload}) {
        if (!active || !payload?.length) {
            return null
        }

        const record = payload[0].payload

        return (
            <div className="price-history-tooltip">
                <strong>Wylot: {formatDate(record.departureDate)}</strong>
                <p>Cena minimalna: {formatPrice(record.price, offer.currency)}</p>
                <span>Odnotowano: {formatDate(record.recordedAt.slice(0, 10))}</span>
            </div>
        )
    }

    return (
        <section className="price-history">
            <h2>Historia minimalnych cen wycieczek</h2>
            <p className="price-history__description">
                {offer.hotelName} · {offer.departureCityName} · {offer.mealTypeName}
            </p>
            <p className="price-history__variant">
                {offer.adults} dor. · {offer.children} dzieci · {offer.nights} nocy
            </p>

            <div className="price-history__chart">
                <ResponsiveContainer width="100%" height={380}>
                    <LineChart data={chartData}>
                        <CartesianGrid strokeDasharray="3 3" vertical={false}/>
                        <XAxis dataKey="timestamp" type="number"
                               domain={['dataMin - 86400000', 'dataMax + 86400000']} //24 * 60 * 60 * 1000 miliseconds in 1 day
                               tickFormatter={formatTimestamp} minTickGap={25}/>
                        <YAxis domain={['auto', 'auto']} width={85}
                               tickFormatter={value => formatPrice(value, offer.currency)}/>
                        <Tooltip content={renderTooltip}/>
                        <Line type="linear" dataKey="price" stroke="#2764e7" strokeWidth={2}
                              dot={{r: 3}} activeDot={{r: 6}}/>
                    </LineChart>
                </ResponsiveContainer>
            </div>

            <div className="price-history__stats">
                <div>
                    <span>Minimum historyczne</span>
                    <strong>{formatPrice(minPrice, offer.currency)}</strong>
                </div>
                <div>
                    <span>Średnia cen minimalnych</span>
                    <strong>{formatPrice(avgPrice, offer.currency)}</strong>
                </div>
                <div>
                    <span>Cena aktualnej oferty</span>
                    <strong>{formatPrice(offer.price, offer.currency)}</strong>
                </div>
            </div>

            <p className="price-history__count">Liczba odnotowanych terminów: {records.length}</p>
            <p className="price-history__note">
                Wykres przedstawia najniższe odnotowane ceny dla poszczególnych terminów wylotu.
                Ceny historyczne mogą nie być już dostępne.
            </p>
        </section>
    )
}

export default PriceHistory