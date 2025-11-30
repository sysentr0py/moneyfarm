package com.moneyfarm.core.facilities.tracking;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.rudderstack.android.sdk.core.MessageType;
import io.sentry.SentryBaseEvent;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.lang3.BooleanUtils;

/* compiled from: TrackingUtilitiesImpl.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JR\u0010\u0004\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0\u00070\u00052\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u00062\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0016J0\u0010\u000e\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0\u00070\u00052\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/core/facilities/tracking/TrackingUtilitiesImpl;", "Lcom/moneyfarm/core/facilities/tracking/TrackingUtilities;", "<init>", "()V", "getTrackableScreenParams", "Lkotlin/Pair;", "", "", "", MessageType.SCREEN, "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "screenId", "description", "extras", "getTrackUserParams", SentryBaseEvent.JsonKeys.USER, "Lcom/moneyfarm/domain/entities/user/UserEntity;", "isNew", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class TrackingUtilitiesImpl implements TrackingUtilities {
    public static final int $stable = 0;

    @Override // com.moneyfarm.core.facilities.tracking.TrackingUtilities
    public Pair<String, Map<String, Object>> getTrackableScreenParams(TrackableScreen screen, String screenId, String description, Map<String, ? extends Object> extras) {
        Intrinsics.checkNotNullParameter(screen, "screen");
        String name = screen.name();
        if (screenId != null) {
            name = name + "_" + screenId;
        }
        if (extras == null) {
            extras = MapsKt.emptyMap();
        }
        Map mutableMap = MapsKt.toMutableMap(extras);
        if (description != null) {
            mutableMap.put("screenTitle", description);
        }
        return TuplesKt.to(name, mutableMap);
    }

    @Override // com.moneyfarm.core.facilities.tracking.TrackingUtilities
    public Pair<String, Map<String, Object>> getTrackUserParams(UserEntity user, boolean isNew) {
        Intrinsics.checkNotNullParameter(user, "user");
        String externalId = user.getExternalId();
        if (externalId == null) {
            externalId = user.getId();
        }
        Pair[] pairArr = new Pair[6];
        pairArr[0] = TuplesKt.to("isNew", isNew ? "true" : BooleanUtils.FALSE);
        pairArr[1] = TuplesKt.to("platform", user.getPlatform().name());
        pairArr[2] = TuplesKt.to("segment", user.getSegment());
        pairArr[3] = TuplesKt.to("wealth_tier", user.getCustomerPackage().getCustomerPackage().getKey());
        pairArr[4] = TuplesKt.to("total_net_contribution", Double.valueOf(user.getFinancialInfo().getNetContribution().doubleValue()));
        pairArr[5] = TuplesKt.to("total_portfolio_value", Double.valueOf(user.getFinancialInfo().getTotalMarketValue().doubleValue()));
        return TuplesKt.to(externalId, MapsKt.mapOf(pairArr));
    }
}
