package com.moneyfarm.data.mappers.payment;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.legacy.Withdraw;
import com.moneyfarm.data.utils.MfDateUtils;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.domain.entities.payment.WithdrawalEntity;
import com.moneyfarm.domain.mapper.Mapper;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Currency;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: WithdrawalMapper.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0016J\u0012\u0010\n\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/moneyfarm/data/mappers/payment/WithdrawalMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/legacy/Withdraw;", "Lcom/moneyfarm/domain/entities/payment/WithdrawalEntity;", "platform", "Lcom/moneyfarm/domain/entities/PlatformEntity;", "<init>", "(Lcom/moneyfarm/domain/entities/PlatformEntity;)V", "mapFrom", "from", "mapTo", TypedValues.TransitionType.S_TO, "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class WithdrawalMapper implements Mapper<Withdraw, WithdrawalEntity> {
    private final PlatformEntity platform;

    /* compiled from: WithdrawalMapper.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Withdraw.Status.values().length];
            try {
                iArr[Withdraw.Status.Pending.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Withdraw.Status.Completed.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Withdraw.Status.Canceled.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Withdraw.Status.Executing.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Withdraw.Status.Executed.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Withdraw.Status.Failed.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public WithdrawalMapper(PlatformEntity platform) {
        Intrinsics.checkNotNullParameter(platform, "platform");
        this.platform = platform;
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public WithdrawalEntity mapFrom(Withdraw from) {
        String symbol;
        String replace$default;
        String obj;
        Number parse;
        WithdrawalEntity.Status status;
        Intrinsics.checkNotNullParameter(from, "from");
        Locale locale = this.platform == PlatformEntity.GB ? Locale.UK : Locale.ITALY;
        Currency currency = NumberFormat.getNumberInstance(locale).getCurrency();
        if (currency != null && (symbol = currency.getSymbol()) != null) {
            NumberFormat decimalFormat = DecimalFormat.getInstance(locale);
            String amount = from.getAmount();
            if (amount != null && (replace$default = StringsKt.replace$default(amount, symbol, "", false, 4, (Object) null)) != null && (obj = StringsKt.trim((CharSequence) replace$default).toString()) != null && (parse = decimalFormat.parse(obj)) != null) {
                double doubleValue = parse.doubleValue();
                Withdraw.Status status2 = from.getStatus();
                switch (status2 == null ? -1 : WhenMappings.$EnumSwitchMapping$0[status2.ordinal()]) {
                    case -1:
                        break;
                    case 0:
                    default:
                        throw new NoWhenBranchMatchedException();
                    case 1:
                        status = WithdrawalEntity.Status.Pending;
                        break;
                    case 2:
                        status = WithdrawalEntity.Status.Completed;
                        break;
                    case 3:
                        status = WithdrawalEntity.Status.Canceled;
                        break;
                    case 4:
                        status = WithdrawalEntity.Status.Executing;
                        break;
                    case 5:
                        status = WithdrawalEntity.Status.Executed;
                        break;
                    case 6:
                        status = WithdrawalEntity.Status.Failed;
                        break;
                }
                WithdrawalEntity.Status status3 = status;
                Long parseServerDateToLong = MfDateUtils.INSTANCE.parseServerDateToLong(from.getRequestDate());
                if (parseServerDateToLong != null) {
                    long longValue = parseServerDateToLong.longValue();
                    String reference = from.getReference();
                    if (reference == null) {
                        return null;
                    }
                    String valueOf = String.valueOf(from.getId());
                    BigDecimal valueOf2 = BigDecimal.valueOf(doubleValue);
                    Intrinsics.checkNotNullExpressionValue(valueOf2, "valueOf(...)");
                    return new WithdrawalEntity(valueOf, new Date(longValue), valueOf2, status3, reference);
                }
            }
        }
        return null;
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public Withdraw mapTo(WithdrawalEntity to) {
        throw new IllegalStateException("Not supported yet");
    }
}
