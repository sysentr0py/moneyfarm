package com.moneyfarm.sections.instrument.corporateactions;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* compiled from: CorporateActionPortfolioElectOptionsUIModel.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 (2\u00020\u0001:\u0002'(B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tBC\b\u0010\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\b\u0010\u000eJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J1\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u000bHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001J%\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0001¢\u0006\u0002\b&R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006)"}, d2 = {"Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionPortfolioElectOptionsUIModel;", "", "portfolioId", "", "name", "portfolioTypeDescription", "option", "Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionElectOptionUIModel;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionElectOptionUIModel;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionElectOptionUIModel;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getPortfolioId", "()Ljava/lang/String;", "getName", "getPortfolioTypeDescription", "getOption", "()Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionElectOptionUIModel;", "component1", "component2", "component3", "component4", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_playStoreRelease", "$serializer", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes10.dex */
public final /* data */ class CorporateActionPortfolioElectOptionsUIModel {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String name;
    private final CorporateActionElectOptionUIModel option;
    private final String portfolioId;
    private final String portfolioTypeDescription;

    public static /* synthetic */ CorporateActionPortfolioElectOptionsUIModel copy$default(CorporateActionPortfolioElectOptionsUIModel corporateActionPortfolioElectOptionsUIModel, String str, String str2, String str3, CorporateActionElectOptionUIModel corporateActionElectOptionUIModel, int i, Object obj) {
        if ((i & 1) != 0) {
            str = corporateActionPortfolioElectOptionsUIModel.portfolioId;
        }
        if ((i & 2) != 0) {
            str2 = corporateActionPortfolioElectOptionsUIModel.name;
        }
        if ((i & 4) != 0) {
            str3 = corporateActionPortfolioElectOptionsUIModel.portfolioTypeDescription;
        }
        if ((i & 8) != 0) {
            corporateActionElectOptionUIModel = corporateActionPortfolioElectOptionsUIModel.option;
        }
        return corporateActionPortfolioElectOptionsUIModel.copy(str, str2, str3, corporateActionElectOptionUIModel);
    }

    /* renamed from: component1, reason: from getter */
    public final String getPortfolioId() {
        return this.portfolioId;
    }

    /* renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: component3, reason: from getter */
    public final String getPortfolioTypeDescription() {
        return this.portfolioTypeDescription;
    }

    /* renamed from: component4, reason: from getter */
    public final CorporateActionElectOptionUIModel getOption() {
        return this.option;
    }

    public final CorporateActionPortfolioElectOptionsUIModel copy(String portfolioId, String name, String portfolioTypeDescription, CorporateActionElectOptionUIModel option) {
        Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(portfolioTypeDescription, "portfolioTypeDescription");
        Intrinsics.checkNotNullParameter(option, "option");
        return new CorporateActionPortfolioElectOptionsUIModel(portfolioId, name, portfolioTypeDescription, option);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CorporateActionPortfolioElectOptionsUIModel)) {
            return false;
        }
        CorporateActionPortfolioElectOptionsUIModel corporateActionPortfolioElectOptionsUIModel = (CorporateActionPortfolioElectOptionsUIModel) other;
        return Intrinsics.areEqual(this.portfolioId, corporateActionPortfolioElectOptionsUIModel.portfolioId) && Intrinsics.areEqual(this.name, corporateActionPortfolioElectOptionsUIModel.name) && Intrinsics.areEqual(this.portfolioTypeDescription, corporateActionPortfolioElectOptionsUIModel.portfolioTypeDescription) && Intrinsics.areEqual(this.option, corporateActionPortfolioElectOptionsUIModel.option);
    }

    public int hashCode() {
        return (((((this.portfolioId.hashCode() * 31) + this.name.hashCode()) * 31) + this.portfolioTypeDescription.hashCode()) * 31) + this.option.hashCode();
    }

    public String toString() {
        return "CorporateActionPortfolioElectOptionsUIModel(portfolioId=" + this.portfolioId + ", name=" + this.name + ", portfolioTypeDescription=" + this.portfolioTypeDescription + ", option=" + this.option + ")";
    }

    /* compiled from: CorporateActionPortfolioElectOptionsUIModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionPortfolioElectOptionsUIModel$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionPortfolioElectOptionsUIModel;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<CorporateActionPortfolioElectOptionsUIModel> serializer() {
            return CorporateActionPortfolioElectOptionsUIModel$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ CorporateActionPortfolioElectOptionsUIModel(int i, String str, String str2, String str3, CorporateActionElectOptionUIModel corporateActionElectOptionUIModel, SerializationConstructorMarker serializationConstructorMarker) {
        if (15 != (i & 15)) {
            PluginExceptionsKt.throwMissingFieldException(i, 15, CorporateActionPortfolioElectOptionsUIModel$$serializer.INSTANCE.getDescriptor());
        }
        this.portfolioId = str;
        this.name = str2;
        this.portfolioTypeDescription = str3;
        this.option = corporateActionElectOptionUIModel;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$app_playStoreRelease(CorporateActionPortfolioElectOptionsUIModel self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.portfolioId);
        output.encodeStringElement(serialDesc, 1, self.name);
        output.encodeStringElement(serialDesc, 2, self.portfolioTypeDescription);
        output.encodeSerializableElement(serialDesc, 3, CorporateActionElectOptionUIModel$$serializer.INSTANCE, self.option);
    }

    public CorporateActionPortfolioElectOptionsUIModel(String portfolioId, String name, String portfolioTypeDescription, CorporateActionElectOptionUIModel option) {
        Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(portfolioTypeDescription, "portfolioTypeDescription");
        Intrinsics.checkNotNullParameter(option, "option");
        this.portfolioId = portfolioId;
        this.name = name;
        this.portfolioTypeDescription = portfolioTypeDescription;
        this.option = option;
    }

    public final String getPortfolioId() {
        return this.portfolioId;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPortfolioTypeDescription() {
        return this.portfolioTypeDescription;
    }

    public final CorporateActionElectOptionUIModel getOption() {
        return this.option;
    }
}
