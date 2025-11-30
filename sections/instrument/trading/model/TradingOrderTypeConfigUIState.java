package com.moneyfarm.sections.instrument.trading.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import io.sentry.protocol.Request;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TradingOrderTypeConfigUIState.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u001dB\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0004HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0010R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001e"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/model/TradingOrderTypeConfigUIState;", "Landroid/os/Parcelable;", "supportedTypes", "", "Lcom/moneyfarm/sections/instrument/trading/model/TradingOrderTypeConfigUIState$Type;", "selectedType", "<init>", "(Ljava/util/List;Lcom/moneyfarm/sections/instrument/trading/model/TradingOrderTypeConfigUIState$Type;)V", "getSupportedTypes", "()Ljava/util/List;", "getSelectedType", "()Lcom/moneyfarm/sections/instrument/trading/model/TradingOrderTypeConfigUIState$Type;", "component1", "component2", "copy", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Type", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class TradingOrderTypeConfigUIState implements Parcelable {
    public static final int $stable = 8;
    public static final Parcelable.Creator<TradingOrderTypeConfigUIState> CREATOR = new Creator();
    private final Type selectedType;
    private final List<Type> supportedTypes;

    /* compiled from: TradingOrderTypeConfigUIState.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Creator implements Parcelable.Creator<TradingOrderTypeConfigUIState> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final TradingOrderTypeConfigUIState createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int readInt = parcel.readInt();
            ArrayList arrayList = new ArrayList(readInt);
            for (int i = 0; i != readInt; i++) {
                arrayList.add(parcel.readParcelable(TradingOrderTypeConfigUIState.class.getClassLoader()));
            }
            return new TradingOrderTypeConfigUIState(arrayList, (Type) parcel.readParcelable(TradingOrderTypeConfigUIState.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final TradingOrderTypeConfigUIState[] newArray(int i) {
            return new TradingOrderTypeConfigUIState[i];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TradingOrderTypeConfigUIState copy$default(TradingOrderTypeConfigUIState tradingOrderTypeConfigUIState, List list, Type type, int i, Object obj) {
        if ((i & 1) != 0) {
            list = tradingOrderTypeConfigUIState.supportedTypes;
        }
        if ((i & 2) != 0) {
            type = tradingOrderTypeConfigUIState.selectedType;
        }
        return tradingOrderTypeConfigUIState.copy(list, type);
    }

    public final List<Type> component1() {
        return this.supportedTypes;
    }

    /* renamed from: component2, reason: from getter */
    public final Type getSelectedType() {
        return this.selectedType;
    }

    public final TradingOrderTypeConfigUIState copy(List<? extends Type> supportedTypes, Type selectedType) {
        Intrinsics.checkNotNullParameter(supportedTypes, "supportedTypes");
        Intrinsics.checkNotNullParameter(selectedType, "selectedType");
        return new TradingOrderTypeConfigUIState(supportedTypes, selectedType);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TradingOrderTypeConfigUIState)) {
            return false;
        }
        TradingOrderTypeConfigUIState tradingOrderTypeConfigUIState = (TradingOrderTypeConfigUIState) other;
        return Intrinsics.areEqual(this.supportedTypes, tradingOrderTypeConfigUIState.supportedTypes) && Intrinsics.areEqual(this.selectedType, tradingOrderTypeConfigUIState.selectedType);
    }

    public int hashCode() {
        return (this.supportedTypes.hashCode() * 31) + this.selectedType.hashCode();
    }

    public String toString() {
        return "TradingOrderTypeConfigUIState(supportedTypes=" + this.supportedTypes + ", selectedType=" + this.selectedType + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        List<Type> list = this.supportedTypes;
        dest.writeInt(list.size());
        Iterator<Type> it = list.iterator();
        while (it.hasNext()) {
            dest.writeParcelable(it.next(), flags);
        }
        dest.writeParcelable(this.selectedType, flags);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TradingOrderTypeConfigUIState(List<? extends Type> supportedTypes, Type selectedType) {
        Intrinsics.checkNotNullParameter(supportedTypes, "supportedTypes");
        Intrinsics.checkNotNullParameter(selectedType, "selectedType");
        this.supportedTypes = supportedTypes;
        this.selectedType = selectedType;
    }

    public final Type getSelectedType() {
        return this.selectedType;
    }

    public final List<Type> getSupportedTypes() {
        return this.supportedTypes;
    }

    /* compiled from: TradingOrderTypeConfigUIState.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u0000 \u00162\u00020\u00012\u00020\u0002:\u0004\u0013\u0014\u0015\u0016J\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0012\u0010\u0003\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u0004\u0018\u00010\bX¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u0006\u0082\u0001\u0003\u0017\u0018\u0019¨\u0006\u001aÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/model/TradingOrderTypeConfigUIState$Type;", "Lcom/moneyfarm/sections/instrument/trading/model/BaseInstrument;", "Landroid/os/Parcelable;", "labelKey", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "getLabelKey-JxLJQgU", "()Ljava/lang/String;", "requiredInputType", "Lcom/moneyfarm/sections/instrument/trading/model/InstrumentTradingInputTypeUI;", "getRequiredInputType", "()Lcom/moneyfarm/sections/instrument/trading/model/InstrumentTradingInputTypeUI;", "label", "", "getLabel", "description", "type", "Lcom/moneyfarm/sections/instrument/trading/model/InstrumentTradingFlowTypeUI;", "description-Y3NiEoA", "(Lcom/moneyfarm/sections/instrument/trading/model/InstrumentTradingFlowTypeUI;)Ljava/lang/String;", "InstantOrder", "LimitOrder", "RecurringOrder", "Companion", "Lcom/moneyfarm/sections/instrument/trading/model/TradingOrderTypeConfigUIState$Type$InstantOrder;", "Lcom/moneyfarm/sections/instrument/trading/model/TradingOrderTypeConfigUIState$Type$LimitOrder;", "Lcom/moneyfarm/sections/instrument/trading/model/TradingOrderTypeConfigUIState$Type$RecurringOrder;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public interface Type extends BaseInstrument, Parcelable {

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = Companion.$$INSTANCE;

        /* renamed from: getLabelKey-JxLJQgU, reason: not valid java name */
        String mo19717getLabelKeyJxLJQgU();

        InstrumentTradingInputTypeUI getRequiredInputType();

        /* compiled from: TradingOrderTypeConfigUIState.kt */
        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\f\u001a\u00020\rJ\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\rR\u0014\u0010\u0004\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\b\u001a\u0004\u0018\u00010\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/model/TradingOrderTypeConfigUIState$Type$InstantOrder;", "Lcom/moneyfarm/sections/instrument/trading/model/TradingOrderTypeConfigUIState$Type;", "<init>", "()V", "labelKey", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "getLabelKey-JxLJQgU", "()Ljava/lang/String;", "requiredInputType", "Lcom/moneyfarm/sections/instrument/trading/model/InstrumentTradingInputTypeUI;", "getRequiredInputType", "()Lcom/moneyfarm/sections/instrument/trading/model/InstrumentTradingInputTypeUI;", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class InstantOrder implements Type {
            public static final int $stable = 0;
            public static final InstantOrder INSTANCE = new InstantOrder();
            public static final Parcelable.Creator<InstantOrder> CREATOR = new Creator();

            /* compiled from: TradingOrderTypeConfigUIState.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final class Creator implements Parcelable.Creator<InstantOrder> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final InstantOrder createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    parcel.readInt();
                    return InstantOrder.INSTANCE;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final InstantOrder[] newArray(int i) {
                    return new InstantOrder[i];
                }
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            @Override // com.moneyfarm.sections.instrument.trading.model.TradingOrderTypeConfigUIState.Type
            public InstrumentTradingInputTypeUI getRequiredInputType() {
                return null;
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeInt(1);
            }

            private InstantOrder() {
            }

            @Override // com.moneyfarm.sections.instrument.trading.model.TradingOrderTypeConfigUIState.Type
            /* renamed from: description-Y3NiEoA */
            public String mo19716descriptionY3NiEoA(InstrumentTradingFlowTypeUI instrumentTradingFlowTypeUI) {
                return super.mo19716descriptionY3NiEoA(instrumentTradingFlowTypeUI);
            }

            @Override // com.moneyfarm.sections.instrument.trading.model.TradingOrderTypeConfigUIState.Type, com.moneyfarm.sections.instrument.trading.model.BaseInstrument
            public String getLabel() {
                return super.getLabel();
            }

            @Override // com.moneyfarm.sections.instrument.trading.model.TradingOrderTypeConfigUIState.Type
            /* renamed from: getLabelKey-JxLJQgU */
            public String mo19717getLabelKeyJxLJQgU() {
                return MfSSmithersKey.INSTANCE.m15380x4377e1ae();
            }
        }

        /* compiled from: TradingOrderTypeConfigUIState.kt */
        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\f\u001a\u00020\rJ\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\rR\u0014\u0010\u0004\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/model/TradingOrderTypeConfigUIState$Type$LimitOrder;", "Lcom/moneyfarm/sections/instrument/trading/model/TradingOrderTypeConfigUIState$Type;", "<init>", "()V", "labelKey", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "getLabelKey-JxLJQgU", "()Ljava/lang/String;", "requiredInputType", "Lcom/moneyfarm/sections/instrument/trading/model/InstrumentTradingInputTypeUI;", "getRequiredInputType", "()Lcom/moneyfarm/sections/instrument/trading/model/InstrumentTradingInputTypeUI;", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class LimitOrder implements Type {
            public static final int $stable = 0;
            public static final LimitOrder INSTANCE = new LimitOrder();
            public static final Parcelable.Creator<LimitOrder> CREATOR = new Creator();

            /* compiled from: TradingOrderTypeConfigUIState.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final class Creator implements Parcelable.Creator<LimitOrder> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final LimitOrder createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    parcel.readInt();
                    return LimitOrder.INSTANCE;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final LimitOrder[] newArray(int i) {
                    return new LimitOrder[i];
                }
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeInt(1);
            }

            private LimitOrder() {
            }

            @Override // com.moneyfarm.sections.instrument.trading.model.TradingOrderTypeConfigUIState.Type
            /* renamed from: description-Y3NiEoA */
            public String mo19716descriptionY3NiEoA(InstrumentTradingFlowTypeUI instrumentTradingFlowTypeUI) {
                return super.mo19716descriptionY3NiEoA(instrumentTradingFlowTypeUI);
            }

            @Override // com.moneyfarm.sections.instrument.trading.model.TradingOrderTypeConfigUIState.Type, com.moneyfarm.sections.instrument.trading.model.BaseInstrument
            public String getLabel() {
                return super.getLabel();
            }

            @Override // com.moneyfarm.sections.instrument.trading.model.TradingOrderTypeConfigUIState.Type
            /* renamed from: getLabelKey-JxLJQgU */
            public String mo19717getLabelKeyJxLJQgU() {
                return MfSSmithersKey.INSTANCE.m15384x95ff2848();
            }

            @Override // com.moneyfarm.sections.instrument.trading.model.TradingOrderTypeConfigUIState.Type
            public InstrumentTradingInputTypeUI getRequiredInputType() {
                return InstrumentTradingInputTypeUI.Unit;
            }
        }

        /* compiled from: TradingOrderTypeConfigUIState.kt */
        @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\u0012\u001a\u00020\u0013J\u0013\u0010\u0014\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\u0016\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\f\u001a\u0004\u0018\u00010\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001f"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/model/TradingOrderTypeConfigUIState$Type$RecurringOrder;", "Lcom/moneyfarm/sections/instrument/trading/model/TradingOrderTypeConfigUIState$Type;", "update", "", "<init>", "(Z)V", "getUpdate", "()Z", "labelKey", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "getLabelKey-JxLJQgU", "()Ljava/lang/String;", "requiredInputType", "Lcom/moneyfarm/sections/instrument/trading/model/InstrumentTradingInputTypeUI;", "getRequiredInputType", "()Lcom/moneyfarm/sections/instrument/trading/model/InstrumentTradingInputTypeUI;", "component1", "copy", "describeContents", "", "equals", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class RecurringOrder implements Type {
            public static final int $stable = 0;
            public static final Parcelable.Creator<RecurringOrder> CREATOR = new Creator();
            private final boolean update;

            /* compiled from: TradingOrderTypeConfigUIState.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final class Creator implements Parcelable.Creator<RecurringOrder> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final RecurringOrder createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    return new RecurringOrder(parcel.readInt() != 0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final RecurringOrder[] newArray(int i) {
                    return new RecurringOrder[i];
                }
            }

            public RecurringOrder() {
                this(false, 1, null);
            }

            public static /* synthetic */ RecurringOrder copy$default(RecurringOrder recurringOrder, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    z = recurringOrder.update;
                }
                return recurringOrder.copy(z);
            }

            /* renamed from: component1, reason: from getter */
            public final boolean getUpdate() {
                return this.update;
            }

            public final RecurringOrder copy(boolean update) {
                return new RecurringOrder(update);
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof RecurringOrder) && this.update == ((RecurringOrder) other).update;
            }

            public int hashCode() {
                return Boolean.hashCode(this.update);
            }

            public String toString() {
                return "RecurringOrder(update=" + this.update + ")";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeInt(this.update ? 1 : 0);
            }

            @Override // com.moneyfarm.sections.instrument.trading.model.TradingOrderTypeConfigUIState.Type
            /* renamed from: description-Y3NiEoA */
            public String mo19716descriptionY3NiEoA(InstrumentTradingFlowTypeUI instrumentTradingFlowTypeUI) {
                return super.mo19716descriptionY3NiEoA(instrumentTradingFlowTypeUI);
            }

            @Override // com.moneyfarm.sections.instrument.trading.model.TradingOrderTypeConfigUIState.Type, com.moneyfarm.sections.instrument.trading.model.BaseInstrument
            public String getLabel() {
                return super.getLabel();
            }

            public RecurringOrder(boolean z) {
                this.update = z;
            }

            public /* synthetic */ RecurringOrder(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? false : z);
            }

            public final boolean getUpdate() {
                return this.update;
            }

            @Override // com.moneyfarm.sections.instrument.trading.model.TradingOrderTypeConfigUIState.Type
            /* renamed from: getLabelKey-JxLJQgU */
            public String mo19717getLabelKeyJxLJQgU() {
                return MfSSmithersKey.INSTANCE.m15389x37fd906a();
            }

            @Override // com.moneyfarm.sections.instrument.trading.model.TradingOrderTypeConfigUIState.Type
            public InstrumentTradingInputTypeUI getRequiredInputType() {
                return InstrumentTradingInputTypeUI.Amount;
            }
        }

        /* compiled from: TradingOrderTypeConfigUIState.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class DefaultImpls {
            @Deprecated
            public static String getLabel(Type type) {
                return Type.super.getLabel();
            }

            @Deprecated
            /* renamed from: description-Y3NiEoA, reason: not valid java name */
            public static String m19718descriptionY3NiEoA(Type type, InstrumentTradingFlowTypeUI type2) {
                Intrinsics.checkNotNullParameter(type2, "type");
                return Type.super.mo19716descriptionY3NiEoA(type2);
            }
        }

        @Override // com.moneyfarm.sections.instrument.trading.model.BaseInstrument
        default String getLabel() {
            return MfS.INSTANCE.m12700smithersCeaDx_A(mo19717getLabelKeyJxLJQgU(), new MfSParam[0]);
        }

        /* renamed from: description-Y3NiEoA, reason: not valid java name */
        default String mo19716descriptionY3NiEoA(InstrumentTradingFlowTypeUI type) {
            Intrinsics.checkNotNullParameter(type, "type");
            if (Intrinsics.areEqual(this, InstantOrder.INSTANCE)) {
                if (type == InstrumentTradingFlowTypeUI.Buy) {
                    return MfSSmithersKey.INSTANCE.m15385x7de3e1eb();
                }
                return MfSSmithersKey.INSTANCE.m15387x9904a921();
            }
            if (Intrinsics.areEqual(this, LimitOrder.INSTANCE)) {
                if (type == InstrumentTradingFlowTypeUI.Buy) {
                    return MfSSmithersKey.INSTANCE.m15381x7ecd3f32();
                }
                return MfSSmithersKey.INSTANCE.m15383xb546f4ba();
            }
            if (this instanceof RecurringOrder) {
                return MfSSmithersKey.INSTANCE.m15388x866ead0e();
            }
            throw new NoWhenBranchMatchedException();
        }

        /* compiled from: TradingOrderTypeConfigUIState.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/model/TradingOrderTypeConfigUIState$Type$Companion;", "", "<init>", "()V", RemoteConfigConstants.ResponseFieldKey.ENTRIES, "", "Lcom/moneyfarm/sections/instrument/trading/model/TradingOrderTypeConfigUIState$Type;", "getEntries", "()Ljava/util/List;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();

            private Companion() {
            }

            public final List<Type> getEntries() {
                return CollectionsKt.listOf((Object[]) new Type[]{InstantOrder.INSTANCE, LimitOrder.INSTANCE, new RecurringOrder(false, 1, null)});
            }
        }
    }
}
