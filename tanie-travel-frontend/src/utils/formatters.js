const dateFormatter = new Intl.DateTimeFormat(
    'pl-PL',
    {
        day: '2-digit',
        month: 'short',
        year: 'numeric'
    }
)

export function formatDate(date) {
    if (!date) {
        return ''
    }

    return dateFormatter.format(
        new Date(`${date}T00:00:00`)
    )
}

export function formatPrice(price, currency) {
    if (price === null || price === undefined) {
        return ''
    }

    if (!currency) {
        return String(price)
    }

    return new Intl.NumberFormat(
        'pl-PL',
        {
            style: 'currency',
            currency,
            maximumFractionDigits: 0
        },
    ).format(price)
}

export function formatGuests(adults, children) {
    const adultsText = adults === 1 ? '1 adult' : `${adults} adults`
    if (!children) {
        return adultsText
    }

    const childrenText = children === 1 ? '1 child' : `${children} children`

    return `${adultsText}, ${childrenText}`
}