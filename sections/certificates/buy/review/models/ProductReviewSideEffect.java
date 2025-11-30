package com.moneyfarm.sections.certificates.buy.review.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductReviewSideEffect.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0001\u0002\u0082\u0001\u0001\u0003¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/certificates/buy/review/models/ProductReviewSideEffect;", "", "Error", "Lcom/moneyfarm/sections/certificates/buy/review/models/ProductReviewSideEffect$Error;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public interface ProductReviewSideEffect {

    /* compiled from: ProductReviewSideEffect.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/certificates/buy/review/models/ProductReviewSideEffect$Error;", "Lcom/moneyfarm/sections/certificates/buy/review/models/ProductReviewSideEffect;", "error", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "<init>", "(Lcom/moneyfarm/domain/entities/error/MfErrorEntity;)V", "getError", "()Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Error implements ProductReviewSideEffect {
        public static final int $stable = 8;
        private final MfErrorEntity error;

        public static /* synthetic */ Error copy$default(Error error, MfErrorEntity mfErrorEntity, int i, Object obj) {
            if ((i & 1) != 0) {
                mfErrorEntity = error.error;
            }
            return error.copy(mfErrorEntity);
        }

        /* renamed from: component1, reason: from getter */
        public final MfErrorEntity getError() {
            return this.error;
        }

        public final Error copy(MfErrorEntity error) {
            Intrinsics.checkNotNullParameter(error, "error");
            return new Error(error);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Error) && Intrinsics.areEqual(this.error, ((Error) other).error);
        }

        public int hashCode() {
            return this.error.hashCode();
        }

        public String toString() {
            return "Error(error=" + this.error + ")";
        }

        public Error(MfErrorEntity error) {
            Intrinsics.checkNotNullParameter(error, "error");
            this.error = error;
        }

        public final MfErrorEntity getError() {
            return this.error;
        }
    }
}
