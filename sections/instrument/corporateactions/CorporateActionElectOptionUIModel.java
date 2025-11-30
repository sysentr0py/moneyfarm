package com.moneyfarm.sections.instrument.corporateactions;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.portfolioInstrument.CorporateActionElectionOptionEntity;
import com.moneyfarm.utils.serializer.BigDecimalSerializer;
import io.sentry.protocol.Request;
import java.math.BigDecimal;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.EnumsKt;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* compiled from: CorporateActionElectOptionUIModel.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 A2\u00020\u0001:\u0002@ABU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fBu\b\u0010\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u000e\u0010\u0014J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0005HÆ\u0003J\t\u0010+\u001a\u00020\u0005HÆ\u0003J\t\u0010,\u001a\u00020\u0005HÆ\u0003J\t\u0010-\u001a\u00020\u0005HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u00100\u001a\u00020\u0005HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\rHÆ\u0003Ji\u00102\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001J\u0013\u00103\u001a\u0002042\b\u00105\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00106\u001a\u00020\u0011HÖ\u0001J\t\u00107\u001a\u00020\u0003HÖ\u0001J%\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020\u00002\u0006\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020>H\u0001¢\u0006\u0002\b?R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001c\u0010\u001aR\u001c\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001e\u0010\u001aR\u001c\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001f\u0010\u0018\u001a\u0004\b \u0010\u001aR\u001e\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b!\u0010\u0018\u001a\u0004\b\"\u0010\u001aR\u001e\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b#\u0010\u0018\u001a\u0004\b$\u0010\u001aR\u001c\u0010\u000b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b%\u0010\u0018\u001a\u0004\b&\u0010\u001aR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(¨\u0006B"}, d2 = {"Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionElectOptionUIModel;", "", "id", "", "availableCash", "Ljava/math/BigDecimal;", "totalQuantity", "electedQuantity", "electableQuantity", "minElectableQuantity", "quantityStepSize", "price", "cashMovementType", "Lcom/moneyfarm/domain/entities/portfolioInstrument/CorporateActionElectionOptionEntity$CashMovementType;", "<init>", "(Ljava/lang/String;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Lcom/moneyfarm/domain/entities/portfolioInstrument/CorporateActionElectionOptionEntity$CashMovementType;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Lcom/moneyfarm/domain/entities/portfolioInstrument/CorporateActionElectionOptionEntity$CashMovementType;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getAvailableCash$annotations", "()V", "getAvailableCash", "()Ljava/math/BigDecimal;", "getTotalQuantity$annotations", "getTotalQuantity", "getElectedQuantity$annotations", "getElectedQuantity", "getElectableQuantity$annotations", "getElectableQuantity", "getMinElectableQuantity$annotations", "getMinElectableQuantity", "getQuantityStepSize$annotations", "getQuantityStepSize", "getPrice$annotations", "getPrice", "getCashMovementType", "()Lcom/moneyfarm/domain/entities/portfolioInstrument/CorporateActionElectionOptionEntity$CashMovementType;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_playStoreRelease", "$serializer", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes10.dex */
public final /* data */ class CorporateActionElectOptionUIModel {
    public static final int $stable = 0;
    private final BigDecimal availableCash;
    private final CorporateActionElectionOptionEntity.CashMovementType cashMovementType;
    private final BigDecimal electableQuantity;
    private final BigDecimal electedQuantity;
    private final String id;
    private final BigDecimal minElectableQuantity;
    private final BigDecimal price;
    private final BigDecimal quantityStepSize;
    private final BigDecimal totalQuantity;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionElectOptionUIModel$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_;
            _childSerializers$_anonymous_ = CorporateActionElectOptionUIModel._childSerializers$_anonymous_();
            return _childSerializers$_anonymous_;
        }
    })};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return EnumsKt.createSimpleEnumSerializer("com.moneyfarm.domain.entities.portfolioInstrument.CorporateActionElectionOptionEntity.CashMovementType", CorporateActionElectionOptionEntity.CashMovementType.values());
    }

    public static /* synthetic */ CorporateActionElectOptionUIModel copy$default(CorporateActionElectOptionUIModel corporateActionElectOptionUIModel, String str, BigDecimal bigDecimal, BigDecimal bigDecimal2, BigDecimal bigDecimal3, BigDecimal bigDecimal4, BigDecimal bigDecimal5, BigDecimal bigDecimal6, BigDecimal bigDecimal7, CorporateActionElectionOptionEntity.CashMovementType cashMovementType, int i, Object obj) {
        if ((i & 1) != 0) {
            str = corporateActionElectOptionUIModel.id;
        }
        if ((i & 2) != 0) {
            bigDecimal = corporateActionElectOptionUIModel.availableCash;
        }
        if ((i & 4) != 0) {
            bigDecimal2 = corporateActionElectOptionUIModel.totalQuantity;
        }
        if ((i & 8) != 0) {
            bigDecimal3 = corporateActionElectOptionUIModel.electedQuantity;
        }
        if ((i & 16) != 0) {
            bigDecimal4 = corporateActionElectOptionUIModel.electableQuantity;
        }
        if ((i & 32) != 0) {
            bigDecimal5 = corporateActionElectOptionUIModel.minElectableQuantity;
        }
        if ((i & 64) != 0) {
            bigDecimal6 = corporateActionElectOptionUIModel.quantityStepSize;
        }
        if ((i & 128) != 0) {
            bigDecimal7 = corporateActionElectOptionUIModel.price;
        }
        if ((i & 256) != 0) {
            cashMovementType = corporateActionElectOptionUIModel.cashMovementType;
        }
        BigDecimal bigDecimal8 = bigDecimal7;
        CorporateActionElectionOptionEntity.CashMovementType cashMovementType2 = cashMovementType;
        BigDecimal bigDecimal9 = bigDecimal5;
        BigDecimal bigDecimal10 = bigDecimal6;
        BigDecimal bigDecimal11 = bigDecimal4;
        BigDecimal bigDecimal12 = bigDecimal2;
        return corporateActionElectOptionUIModel.copy(str, bigDecimal, bigDecimal12, bigDecimal3, bigDecimal11, bigDecimal9, bigDecimal10, bigDecimal8, cashMovementType2);
    }

    @Serializable(with = BigDecimalSerializer.class)
    public static /* synthetic */ void getAvailableCash$annotations() {
    }

    @Serializable(with = BigDecimalSerializer.class)
    public static /* synthetic */ void getElectableQuantity$annotations() {
    }

    @Serializable(with = BigDecimalSerializer.class)
    public static /* synthetic */ void getElectedQuantity$annotations() {
    }

    @Serializable(with = BigDecimalSerializer.class)
    public static /* synthetic */ void getMinElectableQuantity$annotations() {
    }

    @Serializable(with = BigDecimalSerializer.class)
    public static /* synthetic */ void getPrice$annotations() {
    }

    @Serializable(with = BigDecimalSerializer.class)
    public static /* synthetic */ void getQuantityStepSize$annotations() {
    }

    @Serializable(with = BigDecimalSerializer.class)
    public static /* synthetic */ void getTotalQuantity$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final BigDecimal getAvailableCash() {
        return this.availableCash;
    }

    /* renamed from: component3, reason: from getter */
    public final BigDecimal getTotalQuantity() {
        return this.totalQuantity;
    }

    /* renamed from: component4, reason: from getter */
    public final BigDecimal getElectedQuantity() {
        return this.electedQuantity;
    }

    /* renamed from: component5, reason: from getter */
    public final BigDecimal getElectableQuantity() {
        return this.electableQuantity;
    }

    /* renamed from: component6, reason: from getter */
    public final BigDecimal getMinElectableQuantity() {
        return this.minElectableQuantity;
    }

    /* renamed from: component7, reason: from getter */
    public final BigDecimal getQuantityStepSize() {
        return this.quantityStepSize;
    }

    /* renamed from: component8, reason: from getter */
    public final BigDecimal getPrice() {
        return this.price;
    }

    /* renamed from: component9, reason: from getter */
    public final CorporateActionElectionOptionEntity.CashMovementType getCashMovementType() {
        return this.cashMovementType;
    }

    public final CorporateActionElectOptionUIModel copy(String id, BigDecimal availableCash, BigDecimal totalQuantity, BigDecimal electedQuantity, BigDecimal electableQuantity, BigDecimal minElectableQuantity, BigDecimal quantityStepSize, BigDecimal price, CorporateActionElectionOptionEntity.CashMovementType cashMovementType) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(availableCash, "availableCash");
        Intrinsics.checkNotNullParameter(totalQuantity, "totalQuantity");
        Intrinsics.checkNotNullParameter(electedQuantity, "electedQuantity");
        Intrinsics.checkNotNullParameter(electableQuantity, "electableQuantity");
        Intrinsics.checkNotNullParameter(price, "price");
        return new CorporateActionElectOptionUIModel(id, availableCash, totalQuantity, electedQuantity, electableQuantity, minElectableQuantity, quantityStepSize, price, cashMovementType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CorporateActionElectOptionUIModel)) {
            return false;
        }
        CorporateActionElectOptionUIModel corporateActionElectOptionUIModel = (CorporateActionElectOptionUIModel) other;
        return Intrinsics.areEqual(this.id, corporateActionElectOptionUIModel.id) && Intrinsics.areEqual(this.availableCash, corporateActionElectOptionUIModel.availableCash) && Intrinsics.areEqual(this.totalQuantity, corporateActionElectOptionUIModel.totalQuantity) && Intrinsics.areEqual(this.electedQuantity, corporateActionElectOptionUIModel.electedQuantity) && Intrinsics.areEqual(this.electableQuantity, corporateActionElectOptionUIModel.electableQuantity) && Intrinsics.areEqual(this.minElectableQuantity, corporateActionElectOptionUIModel.minElectableQuantity) && Intrinsics.areEqual(this.quantityStepSize, corporateActionElectOptionUIModel.quantityStepSize) && Intrinsics.areEqual(this.price, corporateActionElectOptionUIModel.price) && this.cashMovementType == corporateActionElectOptionUIModel.cashMovementType;
    }

    public int hashCode() {
        int hashCode = ((((((((this.id.hashCode() * 31) + this.availableCash.hashCode()) * 31) + this.totalQuantity.hashCode()) * 31) + this.electedQuantity.hashCode()) * 31) + this.electableQuantity.hashCode()) * 31;
        BigDecimal bigDecimal = this.minElectableQuantity;
        int hashCode2 = (hashCode + (bigDecimal == null ? 0 : bigDecimal.hashCode())) * 31;
        BigDecimal bigDecimal2 = this.quantityStepSize;
        int hashCode3 = (((hashCode2 + (bigDecimal2 == null ? 0 : bigDecimal2.hashCode())) * 31) + this.price.hashCode()) * 31;
        CorporateActionElectionOptionEntity.CashMovementType cashMovementType = this.cashMovementType;
        return hashCode3 + (cashMovementType != null ? cashMovementType.hashCode() : 0);
    }

    public String toString() {
        return "CorporateActionElectOptionUIModel(id=" + this.id + ", availableCash=" + this.availableCash + ", totalQuantity=" + this.totalQuantity + ", electedQuantity=" + this.electedQuantity + ", electableQuantity=" + this.electableQuantity + ", minElectableQuantity=" + this.minElectableQuantity + ", quantityStepSize=" + this.quantityStepSize + ", price=" + this.price + ", cashMovementType=" + this.cashMovementType + ")";
    }

    /* compiled from: CorporateActionElectOptionUIModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionElectOptionUIModel$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionElectOptionUIModel;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<CorporateActionElectOptionUIModel> serializer() {
            return CorporateActionElectOptionUIModel$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ CorporateActionElectOptionUIModel(int i, String str, BigDecimal bigDecimal, BigDecimal bigDecimal2, BigDecimal bigDecimal3, BigDecimal bigDecimal4, BigDecimal bigDecimal5, BigDecimal bigDecimal6, BigDecimal bigDecimal7, CorporateActionElectionOptionEntity.CashMovementType cashMovementType, SerializationConstructorMarker serializationConstructorMarker) {
        if (511 != (i & 511)) {
            PluginExceptionsKt.throwMissingFieldException(i, 511, CorporateActionElectOptionUIModel$$serializer.INSTANCE.getDescriptor());
        }
        this.id = str;
        this.availableCash = bigDecimal;
        this.totalQuantity = bigDecimal2;
        this.electedQuantity = bigDecimal3;
        this.electableQuantity = bigDecimal4;
        this.minElectableQuantity = bigDecimal5;
        this.quantityStepSize = bigDecimal6;
        this.price = bigDecimal7;
        this.cashMovementType = cashMovementType;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$app_playStoreRelease(CorporateActionElectOptionUIModel self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.id);
        output.encodeSerializableElement(serialDesc, 1, BigDecimalSerializer.INSTANCE, self.availableCash);
        output.encodeSerializableElement(serialDesc, 2, BigDecimalSerializer.INSTANCE, self.totalQuantity);
        output.encodeSerializableElement(serialDesc, 3, BigDecimalSerializer.INSTANCE, self.electedQuantity);
        output.encodeSerializableElement(serialDesc, 4, BigDecimalSerializer.INSTANCE, self.electableQuantity);
        output.encodeNullableSerializableElement(serialDesc, 5, BigDecimalSerializer.INSTANCE, self.minElectableQuantity);
        output.encodeNullableSerializableElement(serialDesc, 6, BigDecimalSerializer.INSTANCE, self.quantityStepSize);
        output.encodeSerializableElement(serialDesc, 7, BigDecimalSerializer.INSTANCE, self.price);
        output.encodeNullableSerializableElement(serialDesc, 8, lazyArr[8].getValue(), self.cashMovementType);
    }

    public CorporateActionElectOptionUIModel(String id, BigDecimal availableCash, BigDecimal totalQuantity, BigDecimal electedQuantity, BigDecimal electableQuantity, BigDecimal bigDecimal, BigDecimal bigDecimal2, BigDecimal price, CorporateActionElectionOptionEntity.CashMovementType cashMovementType) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(availableCash, "availableCash");
        Intrinsics.checkNotNullParameter(totalQuantity, "totalQuantity");
        Intrinsics.checkNotNullParameter(electedQuantity, "electedQuantity");
        Intrinsics.checkNotNullParameter(electableQuantity, "electableQuantity");
        Intrinsics.checkNotNullParameter(price, "price");
        this.id = id;
        this.availableCash = availableCash;
        this.totalQuantity = totalQuantity;
        this.electedQuantity = electedQuantity;
        this.electableQuantity = electableQuantity;
        this.minElectableQuantity = bigDecimal;
        this.quantityStepSize = bigDecimal2;
        this.price = price;
        this.cashMovementType = cashMovementType;
    }

    public final String getId() {
        return this.id;
    }

    public final BigDecimal getAvailableCash() {
        return this.availableCash;
    }

    public final BigDecimal getTotalQuantity() {
        return this.totalQuantity;
    }

    public final BigDecimal getElectedQuantity() {
        return this.electedQuantity;
    }

    public final BigDecimal getElectableQuantity() {
        return this.electableQuantity;
    }

    public final BigDecimal getMinElectableQuantity() {
        return this.minElectableQuantity;
    }

    public final BigDecimal getQuantityStepSize() {
        return this.quantityStepSize;
    }

    public final BigDecimal getPrice() {
        return this.price;
    }

    public final CorporateActionElectionOptionEntity.CashMovementType getCashMovementType() {
        return this.cashMovementType;
    }
}
