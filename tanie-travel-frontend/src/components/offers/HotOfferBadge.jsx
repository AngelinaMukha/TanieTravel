import { Flame, TrendingDown } from 'lucide-react'

import { formatPrice } from '../../utils/formatters.js'

const PRICE_STATUS_LABELS = {
    LOWEST_PRICE: 'Najniższa cena w historii',
    SUPER_PRICE: 'Super Niska cena',
    GOOD_PRICE: 'Dobra cena'
}

function HotOfferBadge({ priceAnalysis, currency}) {
    if (!priceAnalysis) {
        return null
    }

    const {historicalMinPrice,
            differenceFromMinimumPercent,
            priceStatus
    } = priceAnalysis

    const label = PRICE_STATUS_LABELS[priceStatus]

    if (!label) {
        return null
    }

    const difference = Number(differenceFromMinimumPercent)

    return (
        <div className={`hot-offer-analysis hot-offer-analysis--${priceStatus.toLowerCase()}`}>
            <div className="hot-offer-analysis__title">
                {priceStatus === 'LOWEST_PRICE' ? (<Flame size={18}/>):(<TrendingDown size={18}/>)}
                <span>{label}</span>
            </div>

            <div className="hot-offer-analysis__minimum">
                Minimum historyczne: {formatPrice(historicalMinPrice, currency)}
            </div>

            {difference > 0 && (
                <div className="hot-offer-analysis__difference">
                    Tylko {difference.toLocaleString('pl-PL')}% powyżej minimum
                </div>
            )}

            {difference < 0 && (
                <div className="hot-offer-analysis__difference">
                    {Math.abs(difference).toLocaleString('pl-PL')}% poniżej minimum
                </div>
            )}
        </div>
    )
}

export default HotOfferBadge