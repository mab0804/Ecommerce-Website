import { useEffect, useState } from "react";
import api from "../api/api";
import "./ReviewSection.css";

export function ReviewSection({ productId }) {

    const [reviews, setReviews] = useState([]);
    const [rating, setRating] = useState(5);
    const [comment, setComment] = useState("");

    const [reviewSubmitted, setReviewSubmitted] =
        useState(false);

    const [error, setError] =
        useState("");

    const [submittingReview,
        setSubmittingReview] =
        useState(false);

    const getReviews = async () => {

        try {

            const response =
                await api.get(
                    `/reviews/${productId}`
                );

            setReviews(response.data);

        } catch (err) {

            console.log(err);

        }
    };

    useEffect(() => {
        getReviews();
    }, [productId]);

    const submitReview = async () => {

        if (!comment.trim()) {
            setError(
                "Please enter a review."
            );
            setReviewSubmitted(false);
            return;
        }

        try {

            setSubmittingReview(true);

            setError("");
            setReviewSubmitted(false);

            await api.post(
                "/reviews",
                {
                    productId,
                    rating,
                    comment
                }
            );

            setReviewSubmitted(true);

            setComment("");
            setRating(5);

            await getReviews();

        } catch (e) {

            setReviewSubmitted(false);

            setError(
                e.response?.data ||
                "Unable to submit review"
            );

        } finally {

            setSubmittingReview(false);

        }
    };

    return (

        <div className="review-section">

            <h2>
                Customer Reviews
            </h2>

            <div className="review-form">

                <select
                    value={rating}
                    onChange={(e) =>
                        setRating(
                            Number(e.target.value)
                        )
                    }
                >
                    <option value="5">
                        ★★★★★
                    </option>

                    <option value="4">
                        ★★★★☆
                    </option>

                    <option value="3">
                        ★★★☆☆
                    </option>

                    <option value="2">
                        ★★☆☆☆
                    </option>

                    <option value="1">
                        ★☆☆☆☆
                    </option>
                </select>

                <textarea
                    placeholder=
                    "Write your review..."
                    value={comment}
                    onChange={(e) =>
                        setComment(
                            e.target.value
                        )
                    }
                />

                <button
                    disabled={
                        submittingReview
                    }
                    onClick={
                        submitReview
                    }
                >
                    {
                        submittingReview
                            ? (
                                <>
                                    <span
                                        className="spinner"
                                    ></span>

                                    Submitting...
                                </>
                            )
                            : "Submit Review"
                    }
                </button>

                {
                    reviewSubmitted && (
                        <div
                            className=
                            "success-message"
                        >
                            Review submitted
                            successfully!
                        </div>
                    )
                }

                {
                    error && (
                        <div
                            className=
                            "error-message"
                        >
                            {error}
                        </div>
                    )
                }

            </div>

            <div className="review-list">

                {
                    reviews.length === 0 && (
                        <p>
                            No reviews yet.
                            Be the first to
                            review this
                            product!
                        </p>
                    )
                }

                {
                    reviews.map(
                        (review) => (

                            <div
                                className=
                                "review-card"
                                key={review.id}
                            >

                                <h4>
                                    {
                                        review.username
                                    }
                                </h4>

                                <div
                                    className=
                                    "review-stars"
                                >
                                    {
                                        "★".repeat(
                                            review.rating
                                        )
                                    }

                                    {
                                        "☆".repeat(
                                            5 -
                                            review.rating
                                        )
                                    }
                                </div>

                                <p>
                                    {
                                        review.comment
                                    }
                                </p>

                            </div>
                        )
                    )
                }

            </div>

        </div>
    );
}