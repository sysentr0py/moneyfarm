package com.moneyfarm.sections.instrument.discovery;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.InstrumentComponentWeightEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.InstrumentEntity;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.instrument.InstrumentUtils;
import com.moneyfarm.sections.instrument.trading.InstrumentUtilsKt;
import defpackage.isNotAttached;
import java.math.BigDecimal;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: XOAssetItemUIModel.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u001d\b\u0087\b\u0018\u0000 )2\u00020\u0001:\u0001)BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0001\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\bHÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\rHÆ\u0003J[\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0003\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0013\u0010%\u001a\u00020\u00052\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020\bHÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006*"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/XOAssetItemUIModel;", "", "instrumentId", "", "hasPromo", "", "iconUrl", "placeholderRes", "", "name", "description", "price", "performancePercentage", "", "<init>", "(Ljava/lang/String;ZLjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;D)V", "getInstrumentId", "()Ljava/lang/String;", "getHasPromo", "()Z", "getIconUrl", "getPlaceholderRes", "()I", "getName", "getDescription", "getPrice", "getPerformancePercentage", "()D", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class XOAssetItemUIModel {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String SECTOR_OTHER = "other";
    private final String description;
    private final boolean hasPromo;
    private final String iconUrl;
    private final String instrumentId;
    private final String name;
    private final double performancePercentage;
    private final int placeholderRes;
    private final String price;

    public static /* synthetic */ XOAssetItemUIModel copy$default(XOAssetItemUIModel xOAssetItemUIModel, String str, boolean z, String str2, int i, String str3, String str4, String str5, double d, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = xOAssetItemUIModel.instrumentId;
        }
        if ((i2 & 2) != 0) {
            z = xOAssetItemUIModel.hasPromo;
        }
        if ((i2 & 4) != 0) {
            str2 = xOAssetItemUIModel.iconUrl;
        }
        if ((i2 & 8) != 0) {
            i = xOAssetItemUIModel.placeholderRes;
        }
        if ((i2 & 16) != 0) {
            str3 = xOAssetItemUIModel.name;
        }
        if ((i2 & 32) != 0) {
            str4 = xOAssetItemUIModel.description;
        }
        if ((i2 & 64) != 0) {
            str5 = xOAssetItemUIModel.price;
        }
        if ((i2 & 128) != 0) {
            d = xOAssetItemUIModel.performancePercentage;
        }
        double d2 = d;
        String str6 = str4;
        String str7 = str5;
        String str8 = str3;
        String str9 = str2;
        return xOAssetItemUIModel.copy(str, z, str9, i, str8, str6, str7, d2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getInstrumentId() {
        return this.instrumentId;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getHasPromo() {
        return this.hasPromo;
    }

    /* renamed from: component3, reason: from getter */
    public final String getIconUrl() {
        return this.iconUrl;
    }

    /* renamed from: component4, reason: from getter */
    public final int getPlaceholderRes() {
        return this.placeholderRes;
    }

    /* renamed from: component5, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: component6, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* renamed from: component7, reason: from getter */
    public final String getPrice() {
        return this.price;
    }

    /* renamed from: component8, reason: from getter */
    public final double getPerformancePercentage() {
        return this.performancePercentage;
    }

    public final XOAssetItemUIModel copy(String instrumentId, boolean hasPromo, String iconUrl, int placeholderRes, String name, String description, String price, double performancePercentage) {
        Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(price, "price");
        return new XOAssetItemUIModel(instrumentId, hasPromo, iconUrl, placeholderRes, name, description, price, performancePercentage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof XOAssetItemUIModel)) {
            return false;
        }
        XOAssetItemUIModel xOAssetItemUIModel = (XOAssetItemUIModel) other;
        return Intrinsics.areEqual(this.instrumentId, xOAssetItemUIModel.instrumentId) && this.hasPromo == xOAssetItemUIModel.hasPromo && Intrinsics.areEqual(this.iconUrl, xOAssetItemUIModel.iconUrl) && this.placeholderRes == xOAssetItemUIModel.placeholderRes && Intrinsics.areEqual(this.name, xOAssetItemUIModel.name) && Intrinsics.areEqual(this.description, xOAssetItemUIModel.description) && Intrinsics.areEqual(this.price, xOAssetItemUIModel.price) && Double.compare(this.performancePercentage, xOAssetItemUIModel.performancePercentage) == 0;
    }

    public int hashCode() {
        int hashCode = ((this.instrumentId.hashCode() * 31) + Boolean.hashCode(this.hasPromo)) * 31;
        String str = this.iconUrl;
        return ((((((((((hashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.placeholderRes)) * 31) + this.name.hashCode()) * 31) + this.description.hashCode()) * 31) + this.price.hashCode()) * 31) + Double.hashCode(this.performancePercentage);
    }

    public String toString() {
        return "XOAssetItemUIModel(instrumentId=" + this.instrumentId + ", hasPromo=" + this.hasPromo + ", iconUrl=" + this.iconUrl + ", placeholderRes=" + this.placeholderRes + ", name=" + this.name + ", description=" + this.description + ", price=" + this.price + ", performancePercentage=" + this.performancePercentage + ")";
    }

    public XOAssetItemUIModel(String instrumentId, boolean z, String str, int i, String name, String description, String price, double d) {
        Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(price, "price");
        this.instrumentId = instrumentId;
        this.hasPromo = z;
        this.iconUrl = str;
        this.placeholderRes = i;
        this.name = name;
        this.description = description;
        this.price = price;
        this.performancePercentage = d;
    }

    public final String getInstrumentId() {
        return this.instrumentId;
    }

    public final boolean getHasPromo() {
        return this.hasPromo;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final int getPlaceholderRes() {
        return this.placeholderRes;
    }

    public final String getName() {
        return this.name;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getPrice() {
        return this.price;
    }

    public final double getPerformancePercentage() {
        return this.performancePercentage;
    }

    /* compiled from: XOAssetItemUIModel.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/XOAssetItemUIModel$Companion;", "", "<init>", "()V", "SECTOR_OTHER", "", "fromInstrumentEntity", "Lcom/moneyfarm/sections/instrument/discovery/XOAssetItemUIModel;", "hasPromo", "", "entity", "Lcom/moneyfarm/domain/entities/portfolioInstrument/InstrumentEntity;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {

        /* compiled from: XOAssetItemUIModel.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[AssetTypeEntity.values().length];
                try {
                    iArr[AssetTypeEntity.ETF.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[AssetTypeEntity.MUTUAL_FUND.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final XOAssetItemUIModel fromInstrumentEntity(boolean hasPromo, InstrumentEntity entity) {
            String str;
            String assetClassName;
            String formatAmount$default;
            Object obj;
            Intrinsics.checkNotNullParameter(entity, "entity");
            InstrumentEntity.InstrumentPrice price = entity.getPrice();
            double current = price != null ? price.getCurrent() : 0.0d;
            double doubleValue = entity.calculatePerformance().component1().doubleValue();
            String id = entity.getId();
            String logo = entity.getLogo();
            int logoPlaceholderRes = InstrumentUtilsKt.getLogoPlaceholderRes(entity);
            String name = entity.getName();
            StringBuilder sb = new StringBuilder();
            sb.append(InstrumentUtils.INSTANCE.toDescription(entity.getAssetType()));
            sb.append(" • ");
            int i = WhenMappings.$EnumSwitchMapping$0[entity.getAssetType().ordinal()];
            if (i == 1 || i == 2) {
                str = id;
                assetClassName = entity.getAssetClassName();
            } else {
                Iterator<T> it = entity.getSectors().iterator();
                if (it.hasNext()) {
                    Object next = it.next();
                    if (it.hasNext()) {
                        double weight = ((InstrumentComponentWeightEntity) next).getWeight();
                        while (true) {
                            Object next2 = it.next();
                            str = id;
                            double weight2 = ((InstrumentComponentWeightEntity) next2).getWeight();
                            if (Double.compare(weight, weight2) < 0) {
                                weight = weight2;
                                next = next2;
                            }
                            if (!it.hasNext()) {
                                break;
                            }
                            id = str;
                        }
                    } else {
                        str = id;
                    }
                    obj = next;
                } else {
                    obj = null;
                    str = id;
                }
                InstrumentComponentWeightEntity instrumentComponentWeightEntity = (InstrumentComponentWeightEntity) obj;
                if (instrumentComponentWeightEntity == null || Intrinsics.areEqual(instrumentComponentWeightEntity.getCode(), "other")) {
                    assetClassName = entity.getAssetClassName();
                } else {
                    assetClassName = isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.m12703constructorimpl("sectors." + instrumentComponentWeightEntity.getCode()), new MfSParam[0]);
                }
            }
            sb.append(assetClassName);
            Unit unit = Unit.INSTANCE;
            String sb2 = sb.toString();
            if (entity.getAssetType() == AssetTypeEntity.BOND) {
                MfStringUtils mfStringUtils = MfStringUtils.INSTANCE;
                BigDecimal multiply = new BigDecimal(String.valueOf(current)).multiply(new BigDecimal(100));
                Intrinsics.checkNotNullExpressionValue(multiply, "multiply(...)");
                formatAmount$default = mfStringUtils.formatBigDecimalToString(multiply);
            } else {
                formatAmount$default = MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, current, false, false, entity.getCurrency(), false, 22, (Object) null);
            }
            return new XOAssetItemUIModel(str, hasPromo, logo, logoPlaceholderRes, name, sb2, formatAmount$default, doubleValue);
        }
    }
}
