

export function ProfileCard({ profile }) {

    const initial =
        profile.username
            .charAt(0)
            .toUpperCase();

    return (
        <div className="profile-card">

            <div className="profile-avatar">
                {initial}
            </div>

            <h2>
                {profile.username}
            </h2>

            <p>
                {profile.email}
            </p>

            <span className="profile-role">
                {profile.role}
            </span>

        </div>
    );
}