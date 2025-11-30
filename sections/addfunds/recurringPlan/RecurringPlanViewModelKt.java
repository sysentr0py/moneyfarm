package com.moneyfarm.sections.addfunds.recurringPlan;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.payment.ActiveRecurringPayment;
import com.moneyfarm.domain.entities.payment.BankEntity;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import defpackage.read;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RecurringPlanViewModel.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\"\u0017\u0010\u0005\u001a\u0004\u0018\u00010\u0006*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b\"\u0015\u0010\t\u001a\u00020\n*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "Ljava/math/BigDecimal;", "Lcom/moneyfarm/domain/entities/payment/ActiveRecurringPayment;", "getAmount", "(Lcom/moneyfarm/domain/entities/payment/ActiveRecurringPayment;)Ljava/math/BigDecimal;", "dayOfMonth", "", "getDayOfMonth", "(Lcom/moneyfarm/domain/entities/payment/ActiveRecurringPayment;)Ljava/lang/Integer;", "label", "", "getLabel", "(Lcom/moneyfarm/domain/entities/payment/ActiveRecurringPayment;)Ljava/lang/String;", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class RecurringPlanViewModelKt {
    public static final BigDecimal getAmount(ActiveRecurringPayment activeRecurringPayment) {
        Intrinsics.checkNotNullParameter(activeRecurringPayment, "<this>");
        if (activeRecurringPayment instanceof ActiveRecurringPayment.Direct) {
            return ((ActiveRecurringPayment.Direct) activeRecurringPayment).getOrder().getAmount();
        }
        if (activeRecurringPayment instanceof ActiveRecurringPayment.Investment) {
            return ((ActiveRecurringPayment.Investment) activeRecurringPayment).getOrder().getAmount();
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final Integer getDayOfMonth(ActiveRecurringPayment activeRecurringPayment) {
        Intrinsics.checkNotNullParameter(activeRecurringPayment, "<this>");
        if (activeRecurringPayment instanceof ActiveRecurringPayment.Direct) {
            return ((ActiveRecurringPayment.Direct) activeRecurringPayment).getOrder().getFrequency().getDay();
        }
        if (activeRecurringPayment instanceof ActiveRecurringPayment.Investment) {
            return ((ActiveRecurringPayment.Investment) activeRecurringPayment).getOrder().getFrequency().getDay();
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final String getLabel(ActiveRecurringPayment activeRecurringPayment) {
        Intrinsics.checkNotNullParameter(activeRecurringPayment, "<this>");
        if (activeRecurringPayment instanceof ActiveRecurringPayment.Direct) {
            StringBuilder sb = new StringBuilder();
            ActiveRecurringPayment.Direct direct = (ActiveRecurringPayment.Direct) activeRecurringPayment;
            String mo11207getBankKn_wCyo = direct.getAccount().mo11207getBankKn_wCyo();
            if (mo11207getBankKn_wCyo != null) {
                sb.append((mo11207getBankKn_wCyo != null ? BankEntity.m11214boximpl(mo11207getBankKn_wCyo) : null).m11222unboximpl());
                sb.append(" - ");
            }
            sb.append(read.maskBankAccount$default(direct.getAccount().getName(), "*", 0, 4, null));
            return sb.toString();
        }
        if (activeRecurringPayment instanceof ActiveRecurringPayment.Investment) {
            return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15351x8025ab20(), new MfSParam[0]);
        }
        throw new NoWhenBranchMatchedException();
    }
}
