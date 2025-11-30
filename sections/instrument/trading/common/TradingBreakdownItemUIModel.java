package com.moneyfarm.sections.instrument.trading.common;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import com.moneyfarm.ds.composables.models.TradingBreakdownSliceTextStyle;
import com.salesforce.marketingcloud.UrlHandler;
import io.sentry.protocol.Device;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TradingBreakdownItemUIModel.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001'BQ\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001a\u001a\u00020\u0004HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0004HÆ\u0003J\u0011\u0010\u001c\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0007HÆ\u0003J\t\u0010\u001d\u001a\u00020\tHÆ\u0003J\t\u0010\u001e\u001a\u00020\u000bHÆ\u0003J\t\u0010\u001f\u001a\u00020\u000bHÆ\u0003J\t\u0010 \u001a\u00020\tHÆ\u0003J]\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\tHÆ\u0001J\u0013\u0010\"\u001a\u00020\t2\b\u0010#\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0004HÖ\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\r\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0016¨\u0006("}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/common/TradingBreakdownItemUIModel;", ExifInterface.GPS_DIRECTION_TRUE, "", "description", "", "value", "infoAction", "Lcom/moneyfarm/sections/instrument/trading/common/TradingBreakdownItemUIModel$InfoAction;", "dividerVisibility", "", "descriptionStyle", "Lcom/moneyfarm/ds/composables/models/TradingBreakdownSliceTextStyle;", "valueStyle", "isLoading", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/sections/instrument/trading/common/TradingBreakdownItemUIModel$InfoAction;ZLcom/moneyfarm/ds/composables/models/TradingBreakdownSliceTextStyle;Lcom/moneyfarm/ds/composables/models/TradingBreakdownSliceTextStyle;Z)V", "getDescription", "()Ljava/lang/String;", "getValue", "getInfoAction", "()Lcom/moneyfarm/sections/instrument/trading/common/TradingBreakdownItemUIModel$InfoAction;", "getDividerVisibility", "()Z", "getDescriptionStyle", "()Lcom/moneyfarm/ds/composables/models/TradingBreakdownSliceTextStyle;", "getValueStyle", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "", "toString", "InfoAction", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class TradingBreakdownItemUIModel<T> {
    public static final int $stable = 8;
    private final String description;
    private final TradingBreakdownSliceTextStyle descriptionStyle;
    private final boolean dividerVisibility;
    private final InfoAction<T> infoAction;
    private final boolean isLoading;
    private final String value;
    private final TradingBreakdownSliceTextStyle valueStyle;

    public static /* synthetic */ TradingBreakdownItemUIModel copy$default(TradingBreakdownItemUIModel tradingBreakdownItemUIModel, String str, String str2, InfoAction infoAction, boolean z, TradingBreakdownSliceTextStyle tradingBreakdownSliceTextStyle, TradingBreakdownSliceTextStyle tradingBreakdownSliceTextStyle2, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = tradingBreakdownItemUIModel.description;
        }
        if ((i & 2) != 0) {
            str2 = tradingBreakdownItemUIModel.value;
        }
        if ((i & 4) != 0) {
            infoAction = tradingBreakdownItemUIModel.infoAction;
        }
        if ((i & 8) != 0) {
            z = tradingBreakdownItemUIModel.dividerVisibility;
        }
        if ((i & 16) != 0) {
            tradingBreakdownSliceTextStyle = tradingBreakdownItemUIModel.descriptionStyle;
        }
        if ((i & 32) != 0) {
            tradingBreakdownSliceTextStyle2 = tradingBreakdownItemUIModel.valueStyle;
        }
        if ((i & 64) != 0) {
            z2 = tradingBreakdownItemUIModel.isLoading;
        }
        TradingBreakdownSliceTextStyle tradingBreakdownSliceTextStyle3 = tradingBreakdownSliceTextStyle2;
        boolean z3 = z2;
        TradingBreakdownSliceTextStyle tradingBreakdownSliceTextStyle4 = tradingBreakdownSliceTextStyle;
        InfoAction infoAction2 = infoAction;
        return tradingBreakdownItemUIModel.copy(str, str2, infoAction2, z, tradingBreakdownSliceTextStyle4, tradingBreakdownSliceTextStyle3, z3);
    }

    /* renamed from: component1, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* renamed from: component2, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    public final InfoAction<T> component3() {
        return this.infoAction;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getDividerVisibility() {
        return this.dividerVisibility;
    }

    /* renamed from: component5, reason: from getter */
    public final TradingBreakdownSliceTextStyle getDescriptionStyle() {
        return this.descriptionStyle;
    }

    /* renamed from: component6, reason: from getter */
    public final TradingBreakdownSliceTextStyle getValueStyle() {
        return this.valueStyle;
    }

    /* renamed from: component7, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    public final TradingBreakdownItemUIModel<T> copy(String description, String value, InfoAction<? extends T> infoAction, boolean dividerVisibility, TradingBreakdownSliceTextStyle descriptionStyle, TradingBreakdownSliceTextStyle valueStyle, boolean isLoading) {
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(descriptionStyle, "descriptionStyle");
        Intrinsics.checkNotNullParameter(valueStyle, "valueStyle");
        return new TradingBreakdownItemUIModel<>(description, value, infoAction, dividerVisibility, descriptionStyle, valueStyle, isLoading);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TradingBreakdownItemUIModel)) {
            return false;
        }
        TradingBreakdownItemUIModel tradingBreakdownItemUIModel = (TradingBreakdownItemUIModel) other;
        return Intrinsics.areEqual(this.description, tradingBreakdownItemUIModel.description) && Intrinsics.areEqual(this.value, tradingBreakdownItemUIModel.value) && Intrinsics.areEqual(this.infoAction, tradingBreakdownItemUIModel.infoAction) && this.dividerVisibility == tradingBreakdownItemUIModel.dividerVisibility && Intrinsics.areEqual(this.descriptionStyle, tradingBreakdownItemUIModel.descriptionStyle) && Intrinsics.areEqual(this.valueStyle, tradingBreakdownItemUIModel.valueStyle) && this.isLoading == tradingBreakdownItemUIModel.isLoading;
    }

    public int hashCode() {
        int hashCode = ((this.description.hashCode() * 31) + this.value.hashCode()) * 31;
        InfoAction<T> infoAction = this.infoAction;
        return ((((((((hashCode + (infoAction == null ? 0 : infoAction.hashCode())) * 31) + Boolean.hashCode(this.dividerVisibility)) * 31) + this.descriptionStyle.hashCode()) * 31) + this.valueStyle.hashCode()) * 31) + Boolean.hashCode(this.isLoading);
    }

    public String toString() {
        return "TradingBreakdownItemUIModel(description=" + this.description + ", value=" + this.value + ", infoAction=" + this.infoAction + ", dividerVisibility=" + this.dividerVisibility + ", descriptionStyle=" + this.descriptionStyle + ", valueStyle=" + this.valueStyle + ", isLoading=" + this.isLoading + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TradingBreakdownItemUIModel(String description, String value, InfoAction<? extends T> infoAction, boolean z, TradingBreakdownSliceTextStyle descriptionStyle, TradingBreakdownSliceTextStyle valueStyle, boolean z2) {
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(descriptionStyle, "descriptionStyle");
        Intrinsics.checkNotNullParameter(valueStyle, "valueStyle");
        this.description = description;
        this.value = value;
        this.infoAction = infoAction;
        this.dividerVisibility = z;
        this.descriptionStyle = descriptionStyle;
        this.valueStyle = valueStyle;
        this.isLoading = z2;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getValue() {
        return this.value;
    }

    public final InfoAction<T> getInfoAction() {
        return this.infoAction;
    }

    public final boolean getDividerVisibility() {
        return this.dividerVisibility;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ TradingBreakdownItemUIModel(String str, String str2, InfoAction infoAction, boolean z, TradingBreakdownSliceTextStyle tradingBreakdownSliceTextStyle, TradingBreakdownSliceTextStyle tradingBreakdownSliceTextStyle2, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, infoAction, z, tradingBreakdownSliceTextStyle, (i & 32) != 0 ? tradingBreakdownSliceTextStyle : tradingBreakdownSliceTextStyle2, (i & 64) != 0 ? false : z2);
        infoAction = (i & 4) != 0 ? null : infoAction;
        z = (i & 8) != 0 ? false : z;
        tradingBreakdownSliceTextStyle = (i & 16) != 0 ? new TradingBreakdownSliceTextStyle(false, null, 3, null) : tradingBreakdownSliceTextStyle;
    }

    public final TradingBreakdownSliceTextStyle getDescriptionStyle() {
        return this.descriptionStyle;
    }

    public final TradingBreakdownSliceTextStyle getValueStyle() {
        return this.valueStyle;
    }

    public final boolean isLoading() {
        return this.isLoading;
    }

    /* compiled from: TradingBreakdownItemUIModel.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u0000*\u0006\b\u0001\u0010\u0001 \u00012\u00020\u0002:\u0002\u0003\u0004\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/common/TradingBreakdownItemUIModel$InfoAction;", ExifInterface.GPS_DIRECTION_TRUE, "", "InfoModal", TypedValues.Custom.NAME, "Lcom/moneyfarm/sections/instrument/trading/common/TradingBreakdownItemUIModel$InfoAction$Custom;", "Lcom/moneyfarm/sections/instrument/trading/common/TradingBreakdownItemUIModel$InfoAction$InfoModal;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public interface InfoAction<T> {

        /* compiled from: TradingBreakdownItemUIModel.kt */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0087@\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u0088\u0001\u0003¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/common/TradingBreakdownItemUIModel$InfoAction$InfoModal;", "Lcom/moneyfarm/sections/instrument/trading/common/TradingBreakdownItemUIModel$InfoAction;", "", Device.JsonKeys.MODEL, "Lcom/moneyfarm/sections/instrument/trading/common/TradingInfoModalUIModel;", "constructor-impl", "(Lcom/moneyfarm/sections/instrument/trading/common/TradingInfoModalUIModel;)Lcom/moneyfarm/sections/instrument/trading/common/TradingInfoModalUIModel;", "getModel", "()Lcom/moneyfarm/sections/instrument/trading/common/TradingInfoModalUIModel;", "equals", "", Request.JsonKeys.OTHER, "", "equals-impl", "(Lcom/moneyfarm/sections/instrument/trading/common/TradingInfoModalUIModel;Ljava/lang/Object;)Z", "hashCode", "", "hashCode-impl", "(Lcom/moneyfarm/sections/instrument/trading/common/TradingInfoModalUIModel;)I", "toString", "", "toString-impl", "(Lcom/moneyfarm/sections/instrument/trading/common/TradingInfoModalUIModel;)Ljava/lang/String;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        @JvmInline
        /* loaded from: classes10.dex */
        public static final class InfoModal implements InfoAction {
            private final TradingInfoModalUIModel model;

            /* renamed from: box-impl, reason: not valid java name */
            public static final /* synthetic */ InfoModal m19523boximpl(TradingInfoModalUIModel tradingInfoModalUIModel) {
                return new InfoModal(tradingInfoModalUIModel);
            }

            /* renamed from: constructor-impl, reason: not valid java name */
            public static TradingInfoModalUIModel m19524constructorimpl(TradingInfoModalUIModel model) {
                Intrinsics.checkNotNullParameter(model, "model");
                return model;
            }

            /* renamed from: equals-impl, reason: not valid java name */
            public static boolean m19525equalsimpl(TradingInfoModalUIModel tradingInfoModalUIModel, Object obj) {
                return (obj instanceof InfoModal) && Intrinsics.areEqual(tradingInfoModalUIModel, ((InfoModal) obj).m19529unboximpl());
            }

            /* renamed from: equals-impl0, reason: not valid java name */
            public static final boolean m19526equalsimpl0(TradingInfoModalUIModel tradingInfoModalUIModel, TradingInfoModalUIModel tradingInfoModalUIModel2) {
                return Intrinsics.areEqual(tradingInfoModalUIModel, tradingInfoModalUIModel2);
            }

            /* renamed from: hashCode-impl, reason: not valid java name */
            public static int m19527hashCodeimpl(TradingInfoModalUIModel tradingInfoModalUIModel) {
                return tradingInfoModalUIModel.hashCode();
            }

            /* renamed from: toString-impl, reason: not valid java name */
            public static String m19528toStringimpl(TradingInfoModalUIModel tradingInfoModalUIModel) {
                return "InfoModal(model=" + tradingInfoModalUIModel + ")";
            }

            public boolean equals(Object obj) {
                return m19525equalsimpl(this.model, obj);
            }

            public int hashCode() {
                return m19527hashCodeimpl(this.model);
            }

            public String toString() {
                return m19528toStringimpl(this.model);
            }

            /* renamed from: unbox-impl, reason: not valid java name */
            public final /* synthetic */ TradingInfoModalUIModel m19529unboximpl() {
                return this.model;
            }

            private /* synthetic */ InfoModal(TradingInfoModalUIModel tradingInfoModalUIModel) {
                this.model = tradingInfoModalUIModel;
            }

            public final TradingInfoModalUIModel getModel() {
                return this.model;
            }
        }

        /* compiled from: TradingBreakdownItemUIModel.kt */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0087@\u0018\u0000*\u0004\b\u0002\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00028\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0003\u001a\u00028\u0002¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007\u0088\u0001\u0003¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/common/TradingBreakdownItemUIModel$InfoAction$Custom;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/moneyfarm/sections/instrument/trading/common/TradingBreakdownItemUIModel$InfoAction;", UrlHandler.ACTION, "constructor-impl", "(Ljava/lang/Object;)Ljava/lang/Object;", "getAction", "()Ljava/lang/Object;", "Ljava/lang/Object;", "equals", "", Request.JsonKeys.OTHER, "", "equals-impl", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "hashCode", "", "hashCode-impl", "(Ljava/lang/Object;)I", "toString", "", "toString-impl", "(Ljava/lang/Object;)Ljava/lang/String;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        @JvmInline
        /* loaded from: classes10.dex */
        public static final class Custom<T> implements InfoAction<T> {
            private final T action;

            /* renamed from: box-impl, reason: not valid java name */
            public static final /* synthetic */ Custom m19516boximpl(Object obj) {
                return new Custom(obj);
            }

            /* renamed from: constructor-impl, reason: not valid java name */
            public static <T> Object m19517constructorimpl(T t) {
                return t;
            }

            /* renamed from: equals-impl, reason: not valid java name */
            public static boolean m19518equalsimpl(Object obj, Object obj2) {
                return (obj2 instanceof Custom) && Intrinsics.areEqual(obj, ((Custom) obj2).getAction());
            }

            /* renamed from: equals-impl0, reason: not valid java name */
            public static final boolean m19519equalsimpl0(Object obj, Object obj2) {
                return Intrinsics.areEqual(obj, obj2);
            }

            /* renamed from: hashCode-impl, reason: not valid java name */
            public static int m19520hashCodeimpl(Object obj) {
                if (obj == null) {
                    return 0;
                }
                return obj.hashCode();
            }

            /* renamed from: toString-impl, reason: not valid java name */
            public static String m19521toStringimpl(Object obj) {
                return "Custom(action=" + obj + ")";
            }

            public boolean equals(Object obj) {
                return m19518equalsimpl(this.action, obj);
            }

            public int hashCode() {
                return m19520hashCodeimpl(this.action);
            }

            public String toString() {
                return m19521toStringimpl(this.action);
            }

            /* renamed from: unbox-impl, reason: not valid java name and from getter */
            public final /* synthetic */ Object getAction() {
                return this.action;
            }

            /* JADX WARN: Multi-variable type inference failed */
            private /* synthetic */ Custom(Object obj) {
                this.action = obj;
            }

            public final T getAction() {
                return this.action;
            }
        }
    }
}
