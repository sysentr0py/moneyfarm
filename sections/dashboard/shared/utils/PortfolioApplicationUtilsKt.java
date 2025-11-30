package com.moneyfarm.sections.dashboard.shared.utils;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.payment.PaymentEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioPromotionInterestsEntity;
import com.moneyfarm.i18n.MfStringUtils;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.text.lookup.StringLookupFactory;

/* compiled from: PortfolioApplicationUtils.kt */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u001a$\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0001\u001a \u0010\u0006\u001a\u0004\u0018\u00010\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001¨\u0006\f"}, d2 = {"getIsaCashTotalInterestsRate", "", "baseRate", "promotionInterests", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioPromotionInterestsEntity;", StringLookupFactory.KEY_DATE, "getPortfolioPaymentStatus", "Lcom/moneyfarm/domain/entities/payment/PaymentEntity$Status;", "payments", "", "Lcom/moneyfarm/domain/entities/payment/PaymentEntity;", "portfolioLegacyId", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PortfolioApplicationUtilsKt {
    public static final String getIsaCashTotalInterestsRate(String baseRate, PortfolioPromotionInterestsEntity portfolioPromotionInterestsEntity, String str) {
        Object obj;
        Number rate;
        int i;
        Intrinsics.checkNotNullParameter(baseRate, "baseRate");
        String str2 = null;
        if (portfolioPromotionInterestsEntity == null) {
            return null;
        }
        if (str != null) {
            Iterator<T> it = portfolioPromotionInterestsEntity.getItems().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                PortfolioPromotionInterestsEntity.Entry entry = (PortfolioPromotionInterestsEntity.Entry) obj;
                if (str.compareTo(entry.getStartDate()) >= 0 && str.compareTo(entry.getEndDate()) <= 0) {
                    break;
                }
            }
            PortfolioPromotionInterestsEntity.Entry entry2 = (PortfolioPromotionInterestsEntity.Entry) obj;
            if (entry2 != null && (rate = entry2.getRate()) != null) {
                double doubleValue = rate.doubleValue();
                String str3 = baseRate;
                int length = str3.length();
                int i2 = 0;
                int i3 = 0;
                while (true) {
                    i = -1;
                    if (i3 >= length) {
                        i3 = -1;
                        break;
                    }
                    if (Character.isDigit(str3.charAt(i3))) {
                        break;
                    }
                    i3++;
                }
                int length2 = str3.length() - 1;
                if (length2 >= 0) {
                    while (true) {
                        int i4 = length2 - 1;
                        if (Character.isDigit(str3.charAt(length2))) {
                            break;
                        }
                        if (i4 < 0) {
                            break;
                        }
                        length2 = i4;
                    }
                }
                length2 = -1;
                String substring = baseRate.substring(i3, length2 + 1);
                Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
                Double doubleOrNull = StringsKt.toDoubleOrNull(substring);
                if (doubleOrNull != null) {
                    double doubleValue2 = doubleOrNull.doubleValue();
                    int length3 = str3.length();
                    while (true) {
                        if (i2 >= length3) {
                            break;
                        }
                        if (str3.charAt(i2) == '%') {
                            i = i2;
                            break;
                        }
                        i2++;
                    }
                    Integer valueOf = Integer.valueOf(i);
                    Integer num = valueOf.intValue() >= 0 ? valueOf : null;
                    if (num != null) {
                        length2 = num.intValue();
                    }
                    str2 = StringsKt.replaceRange((CharSequence) str3, i3, length2 + 1, (CharSequence) MfStringUtils.INSTANCE.formatPercentage(Double.valueOf((doubleValue2 / 100) + doubleValue), true)).toString();
                }
                if (str2 != null) {
                    return str2;
                }
            }
        }
        return baseRate;
    }

    public static final PaymentEntity.Status getPortfolioPaymentStatus(List<PaymentEntity> payments, String str) {
        Object obj;
        Intrinsics.checkNotNullParameter(payments, "payments");
        Iterator<T> it = payments.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            PaymentEntity paymentEntity = (PaymentEntity) obj;
            if (paymentEntity.getStatus() == PaymentEntity.Status.Pending || paymentEntity.getStatus() == PaymentEntity.Status.Clearing) {
                if (Intrinsics.areEqual(paymentEntity.getPortfolioId(), str)) {
                    break;
                }
            }
        }
        PaymentEntity paymentEntity2 = (PaymentEntity) obj;
        if (paymentEntity2 != null) {
            return paymentEntity2.getStatus();
        }
        return null;
    }
}
