package com.moneyfarm.domain.interactor.instrument;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.moneyfarm.domain.entities.portfolio.Currency;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GetFxRateUseCase.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/domain/interactor/instrument/GetFxRateUseCaseRequest;", "", "source", "Lcom/moneyfarm/domain/entities/portfolio/Currency;", FirebaseAnalytics.Param.DESTINATION, "<init>", "(Lcom/moneyfarm/domain/entities/portfolio/Currency;Lcom/moneyfarm/domain/entities/portfolio/Currency;)V", "getSource", "()Lcom/moneyfarm/domain/entities/portfolio/Currency;", "getDestination", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class GetFxRateUseCaseRequest {
    private final Currency destination;
    private final Currency source;

    public static /* synthetic */ GetFxRateUseCaseRequest copy$default(GetFxRateUseCaseRequest getFxRateUseCaseRequest, Currency currency, Currency currency2, int i, Object obj) {
        if ((i & 1) != 0) {
            currency = getFxRateUseCaseRequest.source;
        }
        if ((i & 2) != 0) {
            currency2 = getFxRateUseCaseRequest.destination;
        }
        return getFxRateUseCaseRequest.copy(currency, currency2);
    }

    /* renamed from: component1, reason: from getter */
    public final Currency getSource() {
        return this.source;
    }

    /* renamed from: component2, reason: from getter */
    public final Currency getDestination() {
        return this.destination;
    }

    public final GetFxRateUseCaseRequest copy(Currency source, Currency destination) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(destination, "destination");
        return new GetFxRateUseCaseRequest(source, destination);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetFxRateUseCaseRequest)) {
            return false;
        }
        GetFxRateUseCaseRequest getFxRateUseCaseRequest = (GetFxRateUseCaseRequest) other;
        return this.source == getFxRateUseCaseRequest.source && this.destination == getFxRateUseCaseRequest.destination;
    }

    public int hashCode() {
        return (this.source.hashCode() * 31) + this.destination.hashCode();
    }

    public String toString() {
        return "GetFxRateUseCaseRequest(source=" + this.source + ", destination=" + this.destination + ")";
    }

    public GetFxRateUseCaseRequest(Currency source, Currency destination) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(destination, "destination");
        this.source = source;
        this.destination = destination;
    }

    public final Currency getDestination() {
        return this.destination;
    }

    public final Currency getSource() {
        return this.source;
    }
}
