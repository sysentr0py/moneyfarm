package com.moneyfarm.sections.instrument.trading.instrumentDetail.expire;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.instrument.trading.model.OrderExpiryConfigModel;
import j$.time.DesugarLocalDate;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneOffset;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.apache.commons.text.lookup.StringLookupFactory;

/* compiled from: InstrumentDetailExpireOrderViewModel.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\"B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\nJ\u000e\u0010 \u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\n0\u00148F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u00148F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0016R\u0019\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016¨\u0006#"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/instrumentDetail/expire/InstrumentDetailExpireOrderViewModel;", "Landroidx/lifecycle/ViewModel;", "args", "Lcom/moneyfarm/sections/instrument/trading/instrumentDetail/expire/InstrumentDetailExpireOrderFragmentArgs;", "<init>", "(Lcom/moneyfarm/sections/instrument/trading/instrumentDetail/expire/InstrumentDetailExpireOrderFragmentArgs;)V", "getArgs", "()Lcom/moneyfarm/sections/instrument/trading/instrumentDetail/expire/InstrumentDetailExpireOrderFragmentArgs;", "supportedExpiryTypes", "", "Lcom/moneyfarm/sections/instrument/trading/instrumentDetail/expire/InstrumentDetailExpireOrderViewModel$ExpiryType;", "getSupportedExpiryTypes", "()Ljava/util/List;", "minExpirationForGoodTillDate", "Ljava/util/Date;", "getMinExpirationForGoodTillDate", "()Ljava/util/Date;", "_selectedExpiryTypeFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "selectedExpiryTypeFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getSelectedExpiryTypeFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "_expirationForGoodTillDateFlow", "expirationForGoodTillDateFlow", "getExpirationForGoodTillDateFlow", "orderExpiryConfigModelFlow", "Lcom/moneyfarm/sections/instrument/trading/model/OrderExpiryConfigModel;", "getOrderExpiryConfigModelFlow", "setExpireType", "", "type", "setExpirationForGoodTillDate", StringLookupFactory.KEY_DATE, "ExpiryType", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class InstrumentDetailExpireOrderViewModel extends ViewModel {
    public static final int $stable = 8;
    private final MutableStateFlow<Date> _expirationForGoodTillDateFlow;
    private final MutableStateFlow<ExpiryType> _selectedExpiryTypeFlow;
    private final InstrumentDetailExpireOrderFragmentArgs args;
    private final Date minExpirationForGoodTillDate;
    private final StateFlow<OrderExpiryConfigModel> orderExpiryConfigModelFlow;
    private final List<ExpiryType> supportedExpiryTypes;

    /* compiled from: InstrumentDetailExpireOrderViewModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AssetTypeEntity.values().length];
            try {
                iArr[AssetTypeEntity.BOND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public InstrumentDetailExpireOrderViewModel(InstrumentDetailExpireOrderFragmentArgs args) {
        List<ExpiryType> listOf;
        ExpiryType expiryType;
        Date date;
        Intrinsics.checkNotNullParameter(args, "args");
        this.args = args;
        if (WhenMappings.$EnumSwitchMapping$0[args.getAssetType().ordinal()] == 1) {
            listOf = CollectionsKt.listOf((Object[]) new ExpiryType[]{ExpiryType.Day, ExpiryType.GoodTillDate});
        } else {
            listOf = CollectionsKt.listOf((Object[]) new ExpiryType[]{ExpiryType.GoodTillCancelled, ExpiryType.Day});
        }
        this.supportedExpiryTypes = listOf;
        Date date2 = new Date(DesugarLocalDate.toEpochSecond(LocalDate.now().plusDays(1L), LocalTime.MIDNIGHT, ZoneOffset.UTC) * 1000);
        this.minExpirationForGoodTillDate = date2;
        OrderExpiryConfigModel initialSelection = args.getInitialSelection();
        if (Intrinsics.areEqual(initialSelection, OrderExpiryConfigModel.Day.INSTANCE)) {
            expiryType = ExpiryType.Day;
        } else if (Intrinsics.areEqual(initialSelection, OrderExpiryConfigModel.GoodTillCancelled.INSTANCE)) {
            expiryType = ExpiryType.GoodTillCancelled;
        } else {
            if (!(initialSelection instanceof OrderExpiryConfigModel.GoodTillDate)) {
                throw new NoWhenBranchMatchedException();
            }
            expiryType = ExpiryType.GoodTillDate;
        }
        this._selectedExpiryTypeFlow = StateFlowKt.MutableStateFlow(expiryType);
        OrderExpiryConfigModel initialSelection2 = args.getInitialSelection();
        OrderExpiryConfigModel.GoodTillDate goodTillDate = initialSelection2 instanceof OrderExpiryConfigModel.GoodTillDate ? (OrderExpiryConfigModel.GoodTillDate) initialSelection2 : null;
        if (goodTillDate != null && (date = goodTillDate.getDate()) != null) {
            date2 = date;
        }
        this._expirationForGoodTillDateFlow = StateFlowKt.MutableStateFlow(date2);
        this.orderExpiryConfigModelFlow = FlowKt.stateIn(FlowKt.channelFlow(new InstrumentDetailExpireOrderViewModel$orderExpiryConfigModelFlow$1(this, null)), ViewModelKt.getViewModelScope(this), SharingStarted.INSTANCE.getEagerly(), null);
    }

    public final InstrumentDetailExpireOrderFragmentArgs getArgs() {
        return this.args;
    }

    public final List<ExpiryType> getSupportedExpiryTypes() {
        return this.supportedExpiryTypes;
    }

    public final Date getMinExpirationForGoodTillDate() {
        return this.minExpirationForGoodTillDate;
    }

    public final StateFlow<ExpiryType> getSelectedExpiryTypeFlow() {
        return this._selectedExpiryTypeFlow;
    }

    public final StateFlow<Date> getExpirationForGoodTillDateFlow() {
        return this._expirationForGoodTillDateFlow;
    }

    public final StateFlow<OrderExpiryConfigModel> getOrderExpiryConfigModelFlow() {
        return this.orderExpiryConfigModelFlow;
    }

    public final void setExpireType(ExpiryType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this._selectedExpiryTypeFlow.tryEmit(type);
    }

    public final void setExpirationForGoodTillDate(Date date) {
        Intrinsics.checkNotNullParameter(date, "date");
        this._expirationForGoodTillDateFlow.setValue(date);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: InstrumentDetailExpireOrderViewModel.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\n\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/instrumentDetail/expire/InstrumentDetailExpireOrderViewModel$ExpiryType;", "", "labelKey", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "descriptionKey", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getLabelKey-JxLJQgU", "()Ljava/lang/String;", "Ljava/lang/String;", "getDescriptionKey-JxLJQgU", "GoodTillCancelled", "Day", "GoodTillDate", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class ExpiryType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ExpiryType[] $VALUES;
        private final String descriptionKey;
        private final String labelKey;
        public static final ExpiryType GoodTillCancelled = new ExpiryType("GoodTillCancelled", 0, MfSSmithersKey.INSTANCE.m15289getPortfolioAssetsInstrumentTradingCanceledJxLJQgU(), MfSSmithersKey.INSTANCE.m15290getPortfolioAssetsInstrumentTradingCanceledInfoJxLJQgU());
        public static final ExpiryType Day = new ExpiryType("Day", 1, MfSSmithersKey.INSTANCE.m15291getPortfolioAssetsInstrumentTradingDayJxLJQgU(), MfSSmithersKey.INSTANCE.m15292getPortfolioAssetsInstrumentTradingDayInfoJxLJQgU());
        public static final ExpiryType GoodTillDate = new ExpiryType("GoodTillDate", 2, MfSSmithersKey.INSTANCE.m15307x385f4e87(), MfSSmithersKey.INSTANCE.m15306xd81ea16b());

        private static final /* synthetic */ ExpiryType[] $values() {
            return new ExpiryType[]{GoodTillCancelled, Day, GoodTillDate};
        }

        public static EnumEntries<ExpiryType> getEntries() {
            return $ENTRIES;
        }

        public static ExpiryType valueOf(String str) {
            return (ExpiryType) Enum.valueOf(ExpiryType.class, str);
        }

        public static ExpiryType[] values() {
            return (ExpiryType[]) $VALUES.clone();
        }

        private ExpiryType(String str, int i, String str2, String str3) {
            this.labelKey = str2;
            this.descriptionKey = str3;
        }

        /* renamed from: getDescriptionKey-JxLJQgU, reason: not valid java name and from getter */
        public final String getDescriptionKey() {
            return this.descriptionKey;
        }

        /* renamed from: getLabelKey-JxLJQgU, reason: not valid java name and from getter */
        public final String getLabelKey() {
            return this.labelKey;
        }

        static {
            ExpiryType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }
}
