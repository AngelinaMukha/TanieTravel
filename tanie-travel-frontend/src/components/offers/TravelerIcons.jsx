import {Baby, UserRound} from 'lucide-react'

function TravelerIcons({adults, children,}) {
    return (

        <div className="traveler-icons"
            aria-label={`${adults} dorosłych, ${children} dzieci`}
            title={`${adults} dorosłych, ${children} dzieci`}>

            {Array.from({length: adults,})
                .map((_, index) => (
                <UserRound
                    key={`adult-${index}`}
                    className="traveler-icons__adult"
                    size={20}
                    strokeWidth={2}
                />
            ))}

            {Array.from({
                length: children,
            }).map((_, index) => (
                <Baby
                    key={`child-${index}`}
                    className="traveler-icons__child"
                    size={19}
                    strokeWidth={2}
                />
            ))}
        </div>
    )
}

export default TravelerIcons