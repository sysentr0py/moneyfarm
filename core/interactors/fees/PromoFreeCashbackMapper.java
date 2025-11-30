package com.moneyfarm.core.interactors.fees;

import android.content.Context;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.utils.CommonUtils;
import com.moneyfarm.domain.entities.trading.PromoFreeFeesEntity;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.components.models.NotificationType;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.ui.models.NotificationUiModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PromoFreeCashbackMapper.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tJ\u0018\u0010\n\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tJ\u001a\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tJ\"\u0010\r\u001a\u0004\u0018\u00010\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u0005¨\u0006\u000f"}, d2 = {"Lcom/moneyfarm/core/interactors/fees/PromoFreeCashbackMapper;", "", "<init>", "()V", "hasAnyPromo", "", "entity", "Lcom/moneyfarm/domain/entities/trading/PromoFreeFeesEntity;", "instrumentId", "", "hasRecurringPromo", "alertText", "Lcom/moneyfarm/ui/models/NotificationUiModel;", "getMarkdown", "isRecurringOrder", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class PromoFreeCashbackMapper {
    public static final int $stable = 0;

    public final boolean hasAnyPromo(PromoFreeFeesEntity entity, String instrumentId) {
        PromoFreeFeesEntity.CashBackFees cashBackFees;
        List<String> oneOffInstruments;
        Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
        return ((entity == null || (cashBackFees = entity.getCashBackFees()) == null || (oneOffInstruments = cashBackFees.getOneOffInstruments()) == null) ? false : oneOffInstruments.contains(instrumentId)) || hasRecurringPromo(entity, instrumentId);
    }

    public final boolean hasRecurringPromo(PromoFreeFeesEntity entity, String instrumentId) {
        PromoFreeFeesEntity.CashBackFees cashBackFees;
        List<String> recurringInstruments;
        Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
        if (entity == null || (cashBackFees = entity.getCashBackFees()) == null || (recurringInstruments = cashBackFees.getRecurringInstruments()) == null) {
            return false;
        }
        return recurringInstruments.contains(instrumentId);
    }

    public final NotificationUiModel alertText(PromoFreeFeesEntity entity, String instrumentId) {
        String m12700smithersCeaDx_A;
        Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
        if (entity == null) {
            return null;
        }
        boolean contains = entity.getCashBackFees().getOneOffInstruments().contains(instrumentId);
        boolean contains2 = entity.getCashBackFees().getRecurringInstruments().contains(instrumentId);
        if (contains && contains2) {
            m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16823getPromoCashbackGenericAlertTextJxLJQgU(), new MfSParam[0]);
        } else if (contains && !contains2) {
            m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16824getPromoCashbackOneTimeOrderAlertTextJxLJQgU(), new MfSParam[0]);
        } else {
            if (!contains2 || contains) {
                return null;
            }
            m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16826getPromoCashbackRegularOrderAlertTextJxLJQgU(), new MfSParam[0]);
        }
        return new NotificationUiModel(NotificationType.Tip.INSTANCE, null, m12700smithersCeaDx_A, HugeIcons.INSTANCE.getIcon("gift-card"), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16820getPromoCashbackAlertCtaJxLJQgU(), new MfSParam[0]), new Function1() { // from class: com.moneyfarm.core.interactors.fees.PromoFreeCashbackMapper$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit alertText$lambda$0;
                alertText$lambda$0 = PromoFreeCashbackMapper.alertText$lambda$0((View) obj);
                return alertText$lambda$0;
            }
        }, null, 64, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit alertText$lambda$0(View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        CommonUtils.Companion companion = CommonUtils.INSTANCE;
        Context context = it.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        CommonUtils.Companion.startUrlCustomTab$default(companion, context, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16821getPromoCashbackAlertCtaUrlJxLJQgU(), new MfSParam[0]), false, false, false, 0L, 60, null);
        return Unit.INSTANCE;
    }

    public final String getMarkdown(PromoFreeFeesEntity entity, String instrumentId, boolean isRecurringOrder) {
        Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
        if (entity == null) {
            return null;
        }
        if (isRecurringOrder) {
            String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16827getPromoCashbackRegularOrderDescriptionMarkdownJxLJQgU(), new MfSParam[0]);
            if (entity.getCashBackFees().getRecurringInstruments().contains(instrumentId)) {
                return m12700smithersCeaDx_A;
            }
            return null;
        }
        String m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16825getPromoCashbackOneTimeOrderDescriptionMarkdownJxLJQgU(), new MfSParam[0]);
        if (entity.getCashBackFees().getOneOffInstruments().contains(instrumentId)) {
            return m12700smithersCeaDx_A2;
        }
        return null;
    }
}
