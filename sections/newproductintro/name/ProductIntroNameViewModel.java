package com.moneyfarm.sections.newproductintro.name;

import android.os.Build;
import android.os.Bundle;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModelKt;
import com.adjust.sdk.Constants;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.navigation.routing.NavigationFlow;
import com.moneyfarm.sections.newproductintro.AbsProductIntroViewModel;
import com.moneyfarm.sections.newproductintro.ProductIntroRoute;
import com.moneyfarm.sections.newproductintro.ProductIntroType;
import io.sentry.protocol.Request;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: ProductIntroNameViewModel.kt */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 62\u00020\u0001:\u000267B7\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u000e\u00102\u001a\u0002032\u0006\u00104\u001a\u00020\u0015J\u0006\u00105\u001a\u000203R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0013R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0012X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0013R\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0012X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0013R\u0011\u0010\u0018\u001a\u00020\u00158F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u001b\u001a\u00020\u00158F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001aR\u0011\u0010\u001d\u001a\u00020\u00158F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001aR\u0011\u0010\u001f\u001a\u00020\u00158F¢\u0006\u0006\u001a\u0004\b \u0010\u001aR\u001a\u0010!\u001a\u00020\u00158FX\u0087\u0004¢\u0006\f\u0012\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u001aR\u001a\u0010%\u001a\u00020\u00158FX\u0087\u0004¢\u0006\f\u0012\u0004\b&\u0010#\u001a\u0004\b'\u0010\u001aR\u001a\u0010(\u001a\u00020\u00158FX\u0087\u0004¢\u0006\f\u0012\u0004\b)\u0010#\u001a\u0004\b*\u0010\u001aR\u0014\u0010+\u001a\b\u0012\u0004\u0012\u00020-0,X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010.\u001a\b\u0012\u0004\u0012\u00020-0/¢\u0006\b\n\u0000\u001a\u0004\b0\u00101¨\u00068"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/name/ProductIntroNameViewModel;", "Lcom/moneyfarm/sections/newproductintro/AbsProductIntroViewModel;", "arguments", "Landroid/os/Bundle;", "appRouter", "Lcom/moneyfarm/ds/delegators/AppRouter;", "navigationFlow", "Lcom/moneyfarm/navigation/routing/NavigationFlow;", "Lcom/moneyfarm/sections/newproductintro/ProductIntroRoute;", "userDataSource", "Lcom/moneyfarm/domain/datasource/UserDataSource;", Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH, "Lcom/moneyfarm/core/facilities/tracking/Trackers;", "<init>", "(Landroid/os/Bundle;Lcom/moneyfarm/ds/delegators/AppRouter;Lcom/moneyfarm/navigation/routing/NavigationFlow;Lcom/moneyfarm/domain/datasource/UserDataSource;Lcom/moneyfarm/core/facilities/tracking/Trackers;)V", "productIntroType", "Lcom/moneyfarm/sections/newproductintro/ProductIntroType;", ProductIntroRoute.ProductIntroName.IS_TRANSFER, "", "Ljava/lang/Boolean;", "instrumentId", "", "isRecurring", ProductIntroRoute.ProductIntroName.IS_FIND_CHECK_TRANSFER, "headingTitle", "getHeadingTitle", "()Ljava/lang/String;", "headingMarkdown", "getHeadingMarkdown", "inputLabel", "getInputLabel", "cta", "getCta", "errorInvalid", "getErrorInvalid$annotations", "()V", "getErrorInvalid", "errorMaxLength", "getErrorMaxLength$annotations", "getErrorMaxLength", "errorRequired", "getErrorRequired$annotations", "getErrorRequired", "_productNameFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/moneyfarm/sections/newproductintro/name/ProductIntroNameViewModel$ProductNameData;", "productNameFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getProductNameFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "setPortfolioName", "", "name", "createPortfolioApplication", "Companion", "ProductNameData", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ProductIntroNameViewModel extends AbsProductIntroViewModel {
    public static final int MAX_LENGTH = 50;
    private final MutableStateFlow<ProductNameData> _productNameFlow;
    private final String instrumentId;
    private final Boolean isFindCheckTransfer;
    private final Boolean isRecurring;
    private final Boolean isTransfer;
    private final ProductIntroType productIntroType;
    private final StateFlow<ProductNameData> productNameFlow;
    private final Trackers trackers;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Regex REGEX = new Regex("^[a-zA-Z0-9\\s\\-&£$€%()/!àèéìòù]{1,50}$");

    /* compiled from: ProductIntroNameViewModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ProductIntroType.values().length];
            try {
                iArr[ProductIntroType.LIFE_INSURANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static /* synthetic */ void getErrorInvalid$annotations() {
    }

    public static /* synthetic */ void getErrorMaxLength$annotations() {
    }

    public static /* synthetic */ void getErrorRequired$annotations() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductIntroNameViewModel(Bundle bundle, AppRouter appRouter, NavigationFlow<ProductIntroRoute> navigationFlow, UserDataSource userDataSource, Trackers trackers) {
        super(appRouter, navigationFlow, userDataSource, trackers);
        Object obj;
        String portfolioApplicationName;
        Object serializable;
        Intrinsics.checkNotNullParameter(appRouter, "appRouter");
        Intrinsics.checkNotNullParameter(navigationFlow, "navigationFlow");
        Intrinsics.checkNotNullParameter(userDataSource, "userDataSource");
        Intrinsics.checkNotNullParameter(trackers, "trackers");
        this.trackers = trackers;
        if (bundle != null) {
            String str = null;
            boolean z = false;
            if (Build.VERSION.SDK_INT >= 33) {
                serializable = bundle.getSerializable("productIntroType", ProductIntroType.class);
                obj = serializable;
            } else {
                Object serializable2 = bundle.getSerializable("productIntroType");
                obj = (Serializable) ((ProductIntroType) (serializable2 instanceof ProductIntroType ? serializable2 : null));
            }
            ProductIntroType productIntroType = (ProductIntroType) obj;
            if (productIntroType != null) {
                this.productIntroType = productIntroType;
                this.isTransfer = bundle.containsKey(ProductIntroRoute.ProductIntroName.IS_TRANSFER) ? Boolean.valueOf(bundle.getBoolean(ProductIntroRoute.ProductIntroName.IS_TRANSFER)) : null;
                this.instrumentId = bundle.containsKey(ProductIntroRoute.ProductIntroName.INSTRUMENT_ID) ? bundle.getString(ProductIntroRoute.ProductIntroName.INSTRUMENT_ID) : null;
                this.isRecurring = bundle.containsKey(ProductIntroRoute.IS_RECURRING) ? Boolean.valueOf(bundle.getBoolean(ProductIntroRoute.IS_RECURRING)) : null;
                this.isFindCheckTransfer = bundle.containsKey(ProductIntroRoute.ProductIntroName.IS_FIND_CHECK_TRANSFER) ? Boolean.valueOf(bundle.getBoolean(ProductIntroRoute.ProductIntroName.IS_FIND_CHECK_TRANSFER)) : null;
                UserEntity cachedUserEntity = userDataSource.getCachedUserEntity();
                MutableStateFlow<ProductNameData> MutableStateFlow = StateFlowKt.MutableStateFlow(new ProductNameData((cachedUserEntity == null || (portfolioApplicationName = getPortfolioApplicationName(cachedUserEntity, productIntroType)) == null) ? "" : portfolioApplicationName, str, 2, z ? 1 : 0));
                this._productNameFlow = MutableStateFlow;
                this.productNameFlow = FlowKt.asStateFlow(MutableStateFlow);
                return;
            }
        }
        throw new IllegalArgumentException("PRODUCT_INTRO_TYPE argument cannot be null");
    }

    /* compiled from: ProductIntroNameViewModel.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\u0006\u0010\u0003R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/name/ProductIntroNameViewModel$Companion;", "", "<init>", "()V", "MAX_LENGTH", "", "getMAX_LENGTH$annotations", "REGEX", "Lkotlin/text/Regex;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void getMAX_LENGTH$annotations() {
        }

        private Companion() {
        }
    }

    public final String getHeadingTitle() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16675getProductIntroPortfolioNameTitleJxLJQgU(), new MfSParam[0]);
    }

    public final String getHeadingMarkdown() {
        if (WhenMappings.$EnumSwitchMapping$0[this.productIntroType.ordinal()] == 1) {
            return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16654getProductIntroLifeInsurancePortfolioNameMarkdownJxLJQgU(), new MfSParam[0]);
        }
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16673getProductIntroPortfolioNameMarkdownJxLJQgU(), new MfSParam[0]);
    }

    public final String getInputLabel() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16672getProductIntroPortfolioNameLabelJxLJQgU(), new MfSParam[0]);
    }

    public final String getCta() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16674getProductIntroPortfolioNameSubmitJxLJQgU(), new MfSParam[0]);
    }

    public final String getErrorInvalid() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16669getProductIntroPortfolioNameErrorInvalidJxLJQgU(), new MfSParam[0]);
    }

    public final String getErrorMaxLength() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16670getProductIntroPortfolioNameErrorMaxLengthJxLJQgU(), new MfSParam[0]);
    }

    public final String getErrorRequired() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16671getProductIntroPortfolioNameErrorRequiredJxLJQgU(), new MfSParam[0]);
    }

    public final StateFlow<ProductNameData> getProductNameFlow() {
        return this.productNameFlow;
    }

    public final void setPortfolioName(String name) {
        ProductNameData value;
        ProductNameData productNameData;
        String errorInvalid;
        Intrinsics.checkNotNullParameter(name, "name");
        MutableStateFlow<ProductNameData> mutableStateFlow = this._productNameFlow;
        do {
            value = mutableStateFlow.getValue();
            productNameData = value;
            String str = name;
            if (str.length() == 0) {
                errorInvalid = getErrorRequired();
            } else if (name.length() > 50) {
                errorInvalid = getErrorMaxLength();
            } else {
                errorInvalid = !REGEX.matches(str) ? getErrorInvalid() : null;
            }
        } while (!mutableStateFlow.compareAndSet(value, productNameData.copy(name, errorInvalid)));
    }

    public final void createPortfolioApplication() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new ProductIntroNameViewModel$createPortfolioApplication$1(this, null), 3, null);
    }

    /* compiled from: ProductIntroNameViewModel.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/name/ProductIntroNameViewModel$ProductNameData;", "", "name", "", "error", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getError", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class ProductNameData {
        public static final int $stable = 0;
        private final String error;
        private final String name;

        public static /* synthetic */ ProductNameData copy$default(ProductNameData productNameData, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = productNameData.name;
            }
            if ((i & 2) != 0) {
                str2 = productNameData.error;
            }
            return productNameData.copy(str, str2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* renamed from: component2, reason: from getter */
        public final String getError() {
            return this.error;
        }

        public final ProductNameData copy(String name, String error) {
            Intrinsics.checkNotNullParameter(name, "name");
            return new ProductNameData(name, error);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ProductNameData)) {
                return false;
            }
            ProductNameData productNameData = (ProductNameData) other;
            return Intrinsics.areEqual(this.name, productNameData.name) && Intrinsics.areEqual(this.error, productNameData.error);
        }

        public int hashCode() {
            int hashCode = this.name.hashCode() * 31;
            String str = this.error;
            return hashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "ProductNameData(name=" + this.name + ", error=" + this.error + ")";
        }

        public ProductNameData(String name, String str) {
            Intrinsics.checkNotNullParameter(name, "name");
            this.name = name;
            this.error = str;
        }

        public /* synthetic */ ProductNameData(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : str2);
        }

        public final String getError() {
            return this.error;
        }

        public final String getName() {
            return this.name;
        }
    }
}
