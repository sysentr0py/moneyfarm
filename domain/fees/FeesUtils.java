package com.moneyfarm.domain.fees;

import android.content.Context;
import android.view.View;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import com.moneyfarm.composeext.permissions.PermissionsRequester;
import com.moneyfarm.dialogs.BottomSheetWrapContentDialog;
import com.moneyfarm.dialogs.bottomsheets.FeesTableBottomSheet;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.product.InvestmentAllocationEntity;
import com.moneyfarm.domain.entities.product.InvestmentStyleEntity;
import com.moneyfarm.domain.entities.product.ManagementFeesEntity;
import com.moneyfarm.domain.entities.product.ProductEntity;
import com.moneyfarm.domain.fees.FeesUtils;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.dashboard.shared.models.UiModelTag;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.FeatureList;
import com.moneyfarm.ui.compose.CustodyFeeContentKt;
import io.sentry.protocol.Request;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* compiled from: FeesUtils.kt */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0004\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001.B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JD\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012J\"\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\t\u001a\u00020\nH\u0002J\u0014\u0010\u0017\u001a\u00020\u0018*\u00020\u00122\b\b\u0002\u0010\u0019\u001a\u00020\u001aJ\n\u0010\u001b\u001a\u00020\u0018*\u00020\u0012J\u001a\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nJ\u0018\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0002J\u0016\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\u0006\u0010\"\u001a\u00020#J\u0016\u0010$\u001a\u00020%2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#J,\u0010(\u001a\u00020)2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010*\u001a\u00020+2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020%0-¨\u0006/"}, d2 = {"Lcom/moneyfarm/domain/fees/FeesUtils;", "", "<init>", "()V", "mapFeesFromProduct", "", "Lcom/moneyfarm/dialogs/bottomsheets/FeesTableBottomSheet$TableData$SectionData;", "fees", "Lcom/moneyfarm/domain/entities/product/ManagementFeesEntity;", "product", "Lcom/moneyfarm/domain/entities/product/ProductEntity;", "investmentAllocation", "Lcom/moneyfarm/domain/entities/product/InvestmentAllocationEntity;", "investmentStyle", "Lcom/moneyfarm/domain/entities/product/InvestmentStyleEntity;", "platform", "Lcom/moneyfarm/domain/entities/PlatformEntity;", "minimumInvestedAmount", "", "mapBracketRow", "Lcom/moneyfarm/dialogs/bottomsheets/FeesTableBottomSheet$TableData$SectionData$EntryData;", "bracket", "Lcom/moneyfarm/domain/entities/product/ManagementFeesEntity$BracketEntity;", "formatAmount", "", "withDecimals", "", "formatPercentage", "getFeatures", "Lcom/moneyfarm/dialogs/bottomsheets/FeesTableBottomSheet$FeaturesData;", "getFeesTableBottomSheet", "Lcom/moneyfarm/dialogs/bottomsheets/FeesTableBottomSheet;", "context", "Landroid/content/Context;", "data", "Lcom/moneyfarm/dialogs/bottomsheets/FeesTableBottomSheet$BottomSheetData;", "showFeesBottomSheet", "", Request.JsonKeys.FRAGMENT, "Landroidx/fragment/app/Fragment;", "getFeesBottomSheetContent", "Landroid/view/View;", "permissionsRequester", "Lcom/moneyfarm/composeext/permissions/PermissionsRequester;", "onDismiss", "Lkotlin/Function0;", "FeesUI", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class FeesUtils {
    public static final int $stable = 0;
    public static final FeesUtils INSTANCE = new FeesUtils();

    /* compiled from: FeesUtils.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[ManagementFeesEntity.BracketTypeEntity.values().length];
            try {
                iArr[ManagementFeesEntity.BracketTypeEntity.Percentage.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ManagementFeesEntity.BracketTypeEntity.Fixed.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[PlatformEntity.values().length];
            try {
                iArr2[PlatformEntity.IT.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[PlatformEntity.GB.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[ProductEntity.values().length];
            try {
                iArr3[ProductEntity.PipDiscretionary.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr3[ProductEntity.GiaDiscretionary.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr3[ProductEntity.LifeInsuranceDiscretionary.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    private FeesUtils() {
    }

    /* compiled from: FeesUtils.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/domain/fees/FeesUtils$FeesUI;", "", "Loading", "Error", "Success", "Lcom/moneyfarm/domain/fees/FeesUtils$FeesUI$Error;", "Lcom/moneyfarm/domain/fees/FeesUtils$FeesUI$Loading;", "Lcom/moneyfarm/domain/fees/FeesUtils$FeesUI$Success;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public interface FeesUI {

        /* compiled from: FeesUtils.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/domain/fees/FeesUtils$FeesUI$Loading;", "Lcom/moneyfarm/domain/fees/FeesUtils$FeesUI;", "loading", "", "<init>", "(Z)V", "getLoading", "()Z", "component1", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* data */ class Loading implements FeesUI {
            public static final int $stable = 0;
            private final boolean loading;

            public static /* synthetic */ Loading copy$default(Loading loading, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    z = loading.loading;
                }
                return loading.copy(z);
            }

            /* renamed from: component1, reason: from getter */
            public final boolean getLoading() {
                return this.loading;
            }

            public final Loading copy(boolean loading) {
                return new Loading(loading);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Loading) && this.loading == ((Loading) other).loading;
            }

            public int hashCode() {
                return Boolean.hashCode(this.loading);
            }

            public String toString() {
                return "Loading(loading=" + this.loading + ")";
            }

            public Loading(boolean z) {
                this.loading = z;
            }

            public final boolean getLoading() {
                return this.loading;
            }
        }

        /* compiled from: FeesUtils.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/domain/fees/FeesUtils$FeesUI$Error;", "Lcom/moneyfarm/domain/fees/FeesUtils$FeesUI;", "error", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "<init>", "(Lcom/moneyfarm/domain/entities/error/MfErrorEntity;)V", "getError", "()Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* data */ class Error implements FeesUI {
            public static final int $stable = 8;
            private final MfErrorEntity error;

            public static /* synthetic */ Error copy$default(Error error, MfErrorEntity mfErrorEntity, int i, Object obj) {
                if ((i & 1) != 0) {
                    mfErrorEntity = error.error;
                }
                return error.copy(mfErrorEntity);
            }

            /* renamed from: component1, reason: from getter */
            public final MfErrorEntity getError() {
                return this.error;
            }

            public final Error copy(MfErrorEntity error) {
                Intrinsics.checkNotNullParameter(error, "error");
                return new Error(error);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Error) && Intrinsics.areEqual(this.error, ((Error) other).error);
            }

            public int hashCode() {
                return this.error.hashCode();
            }

            public String toString() {
                return "Error(error=" + this.error + ")";
            }

            public Error(MfErrorEntity error) {
                Intrinsics.checkNotNullParameter(error, "error");
                this.error = error;
            }

            public final MfErrorEntity getError() {
                return this.error;
            }
        }

        /* compiled from: FeesUtils.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/domain/fees/FeesUtils$FeesUI$Success;", "Lcom/moneyfarm/domain/fees/FeesUtils$FeesUI;", "data", "Lcom/moneyfarm/dialogs/bottomsheets/FeesTableBottomSheet$BottomSheetData;", "<init>", "(Lcom/moneyfarm/dialogs/bottomsheets/FeesTableBottomSheet$BottomSheetData;)V", "getData", "()Lcom/moneyfarm/dialogs/bottomsheets/FeesTableBottomSheet$BottomSheetData;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* data */ class Success implements FeesUI {
            public static final int $stable = 8;
            private final FeesTableBottomSheet.BottomSheetData data;

            public static /* synthetic */ Success copy$default(Success success, FeesTableBottomSheet.BottomSheetData bottomSheetData, int i, Object obj) {
                if ((i & 1) != 0) {
                    bottomSheetData = success.data;
                }
                return success.copy(bottomSheetData);
            }

            /* renamed from: component1, reason: from getter */
            public final FeesTableBottomSheet.BottomSheetData getData() {
                return this.data;
            }

            public final Success copy(FeesTableBottomSheet.BottomSheetData data) {
                Intrinsics.checkNotNullParameter(data, "data");
                return new Success(data);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Success) && Intrinsics.areEqual(this.data, ((Success) other).data);
            }

            public int hashCode() {
                return this.data.hashCode();
            }

            public String toString() {
                return "Success(data=" + this.data + ")";
            }

            public Success(FeesTableBottomSheet.BottomSheetData data) {
                Intrinsics.checkNotNullParameter(data, "data");
                this.data = data;
            }

            public final FeesTableBottomSheet.BottomSheetData getData() {
                return this.data;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0063, code lost:
    
        if (r10 != null) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List<FeesTableBottomSheet.TableData.SectionData> mapFeesFromProduct(List<ManagementFeesEntity> fees, ProductEntity product, InvestmentAllocationEntity investmentAllocation, InvestmentStyleEntity investmentStyle, PlatformEntity platform, Number minimumInvestedAmount) {
        Object obj;
        List emptyList;
        List listOf;
        String m13808getFeesTableTitleFlatFeeManagedPortfoliosJxLJQgU;
        String m12700smithersCeaDx_A;
        List<ManagementFeesEntity.BracketEntity> brackets;
        Intrinsics.checkNotNullParameter(fees, "fees");
        Intrinsics.checkNotNullParameter(product, "product");
        Intrinsics.checkNotNullParameter(investmentAllocation, "investmentAllocation");
        Intrinsics.checkNotNullParameter(investmentStyle, "investmentStyle");
        Intrinsics.checkNotNullParameter(platform, "platform");
        Iterator<T> it = fees.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            ManagementFeesEntity managementFeesEntity = (ManagementFeesEntity) obj;
            if (managementFeesEntity.getProduct() == product && managementFeesEntity.getInvestmentAllocation() == investmentAllocation && managementFeesEntity.getInvestmentStyle() == investmentStyle) {
                break;
            }
        }
        ManagementFeesEntity managementFeesEntity2 = (ManagementFeesEntity) obj;
        if (managementFeesEntity2 != null && (brackets = managementFeesEntity2.getBrackets()) != null) {
            final Comparator comparator = new Comparator() { // from class: com.moneyfarm.domain.fees.FeesUtils$mapFeesFromProduct$$inlined$compareBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Double.valueOf(((ManagementFeesEntity.BracketEntity) t).getFrom().doubleValue()), Double.valueOf(((ManagementFeesEntity.BracketEntity) t2).getFrom().doubleValue()));
                }
            };
            emptyList = CollectionsKt.sortedWith(brackets, new Comparator() { // from class: com.moneyfarm.domain.fees.FeesUtils$mapFeesFromProduct$$inlined$thenBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    Integer num;
                    Integer num2;
                    int compare = comparator.compare(t, t2);
                    if (compare != 0) {
                        return compare;
                    }
                    int i = FeesUtils.WhenMappings.$EnumSwitchMapping$0[((ManagementFeesEntity.BracketEntity) t).getType().ordinal()];
                    if (i == 1) {
                        num = (Comparable) 0;
                    } else {
                        if (i != 2) {
                            throw new NoWhenBranchMatchedException();
                        }
                        num = (Comparable) 1;
                    }
                    int i2 = FeesUtils.WhenMappings.$EnumSwitchMapping$0[((ManagementFeesEntity.BracketEntity) t2).getType().ordinal()];
                    if (i2 == 1) {
                        num2 = (Comparable) 0;
                    } else {
                        if (i2 != 2) {
                            throw new NoWhenBranchMatchedException();
                        }
                        num2 = (Comparable) 1;
                    }
                    return ComparisonsKt.compareValues(num, num2);
                }
            });
        }
        emptyList = CollectionsKt.emptyList();
        int i = WhenMappings.$EnumSwitchMapping$1[platform.ordinal()];
        if (i == 1) {
            listOf = CollectionsKt.listOf(emptyList);
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            listOf = emptyList.size() <= 4 ? CollectionsKt.listOf(emptyList) : CollectionsKt.listOf((Object[]) new List[]{CollectionsKt.slice(emptyList, new IntRange(0, 3)), CollectionsKt.slice(emptyList, new IntRange(4, CollectionsKt.getLastIndex(emptyList)))});
        }
        int size = listOf.size();
        if (size == 1) {
            if (WhenMappings.$EnumSwitchMapping$2[product.ordinal()] == 1) {
                m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13809getFeesTableTitleFlatFeeManagedPortfoliosPipJxLJQgU(), new MfSParam[0]);
            } else {
                MfS.Companion companion = MfS.INSTANCE;
                if (((List) CollectionsKt.first(listOf)).size() > 1) {
                    m13808getFeesTableTitleFlatFeeManagedPortfoliosJxLJQgU = MfSSmithersKey.INSTANCE.m13803getFeesTableTitleAnyAmountManagedPortfoliosJxLJQgU();
                } else {
                    m13808getFeesTableTitleFlatFeeManagedPortfoliosJxLJQgU = MfSSmithersKey.INSTANCE.m13808getFeesTableTitleFlatFeeManagedPortfoliosJxLJQgU();
                }
                m12700smithersCeaDx_A = companion.m12700smithersCeaDx_A(m13808getFeesTableTitleFlatFeeManagedPortfoliosJxLJQgU, new MfSParam[0]);
            }
            Iterable iterable = (Iterable) CollectionsKt.first(listOf);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
            Iterator it2 = iterable.iterator();
            while (it2.hasNext()) {
                arrayList.add(INSTANCE.mapBracketRow((ManagementFeesEntity.BracketEntity) it2.next(), minimumInvestedAmount, product));
            }
            return CollectionsKt.listOf(new FeesTableBottomSheet.TableData.SectionData(m12700smithersCeaDx_A, arrayList));
        }
        if (size == 2) {
            Number from = ((ManagementFeesEntity.BracketEntity) CollectionsKt.first((List) listOf.get(1))).getFrom();
            FeesTableBottomSheet.TableData.SectionData[] sectionDataArr = new FeesTableBottomSheet.TableData.SectionData[2];
            String m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13804getFeesTableTitleBelowManagedPortfoliosJxLJQgU(), new MfSParam(MfSParam.Key.Value.INSTANCE, formatAmount$default(INSTANCE, from, false, 1, null)));
            Iterable iterable2 = (Iterable) listOf.get(0);
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable2, 10));
            Iterator it3 = iterable2.iterator();
            while (it3.hasNext()) {
                arrayList2.add(INSTANCE.mapBracketRow((ManagementFeesEntity.BracketEntity) it3.next(), minimumInvestedAmount, product));
            }
            sectionDataArr[0] = new FeesTableBottomSheet.TableData.SectionData(m12700smithersCeaDx_A2, arrayList2);
            String m12700smithersCeaDx_A3 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13802getFeesTableTitleAboveManagedPortfoliosJxLJQgU(), new MfSParam(MfSParam.Key.Value.INSTANCE, formatAmount$default(INSTANCE, from, false, 1, null)));
            Iterable iterable3 = (Iterable) listOf.get(1);
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable3, 10));
            Iterator it4 = iterable3.iterator();
            while (it4.hasNext()) {
                arrayList3.add(INSTANCE.mapBracketRow((ManagementFeesEntity.BracketEntity) it4.next(), minimumInvestedAmount, product));
            }
            sectionDataArr[1] = new FeesTableBottomSheet.TableData.SectionData(m12700smithersCeaDx_A3, arrayList3);
            return CollectionsKt.listOf((Object[]) sectionDataArr);
        }
        return CollectionsKt.emptyList();
    }

    private final FeesTableBottomSheet.TableData.SectionData.EntryData mapBracketRow(ManagementFeesEntity.BracketEntity bracket, Number minimumInvestedAmount, ProductEntity product) {
        String m12700smithersCeaDx_A;
        String formatPercentage;
        if (minimumInvestedAmount == null) {
            minimumInvestedAmount = bracket.getFrom();
        }
        double max = Math.max(minimumInvestedAmount.doubleValue(), bracket.getFrom().doubleValue());
        if (WhenMappings.$EnumSwitchMapping$2[product.ordinal()] == 1) {
            int i = WhenMappings.$EnumSwitchMapping$0[bracket.getType().ordinal()];
            if (i == 1) {
                m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13811getFeesTableTitleFromManagedPortfoliosPipJxLJQgU(), new MfSParam[0]);
            } else {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13807getFeesTableTitleFixedManagedPortfoliosPipJxLJQgU(), new MfSParam[0]);
            }
            int i2 = WhenMappings.$EnumSwitchMapping$0[bracket.getType().ordinal()];
            if (i2 == 1) {
                formatPercentage = formatPercentage(Double.valueOf(bracket.getGrossFee()));
            } else {
                if (i2 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                formatPercentage = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13812getFeesTableValueFixedManagedPortfoliosPipJxLJQgU(), new MfSParam(MfSParam.Key.Value.INSTANCE, formatAmount$default(this, Double.valueOf(bracket.getFee()), false, 1, null)));
            }
            Double grossDiscountedFee = bracket.getGrossDiscountedFee();
            return new FeesTableBottomSheet.TableData.SectionData.EntryData(m12700smithersCeaDx_A, formatPercentage, grossDiscountedFee != null ? formatPercentage(grossDiscountedFee) : null);
        }
        String m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13810getFeesTableTitleFromManagedPortfoliosJxLJQgU(), new MfSParam(MfSParam.Key.Value.INSTANCE, formatAmount$default(this, Double.valueOf(max), false, 1, null)));
        String formatPercentage2 = formatPercentage(Double.valueOf(bracket.getGrossFee()));
        Double grossDiscountedFee2 = bracket.getGrossDiscountedFee();
        return new FeesTableBottomSheet.TableData.SectionData.EntryData(m12700smithersCeaDx_A2, formatPercentage2, grossDiscountedFee2 != null ? formatPercentage(grossDiscountedFee2) : null);
    }

    public static /* synthetic */ String formatAmount$default(FeesUtils feesUtils, Number number, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return feesUtils.formatAmount(number, z);
    }

    public final String formatAmount(Number number, boolean z) {
        Intrinsics.checkNotNullParameter(number, "<this>");
        return MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, number.doubleValue(), z, false, (String) null, false, 28, (Object) null);
    }

    public final String formatPercentage(Number number) {
        Intrinsics.checkNotNullParameter(number, "<this>");
        return MfStringUtils.INSTANCE.formatPercentage(number, true);
    }

    public static /* synthetic */ FeesTableBottomSheet.FeaturesData getFeatures$default(FeesUtils feesUtils, PlatformEntity platformEntity, ProductEntity productEntity, int i, Object obj) {
        if ((i & 2) != 0) {
            productEntity = null;
        }
        return feesUtils.getFeatures(platformEntity, productEntity);
    }

    public final FeesTableBottomSheet.FeaturesData getFeatures(PlatformEntity platform, ProductEntity product) {
        Intrinsics.checkNotNullParameter(platform, "platform");
        String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13762getFeesTableBulletTitleManagedPortfoliosJxLJQgU(), new MfSParam[0]);
        FeatureList.Item[] itemArr = new FeatureList.Item[4];
        itemArr[0] = new FeatureList.Item(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13748getFeesTableBullet1TitleManagedPortfoliosJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13746getFeesTableBullet1TextManagedPortfoliosJxLJQgU(), new MfSParam[0]), null, HugeIcons.INSTANCE.getIcon("user-account"), null, 20, null);
        int i = WhenMappings.$EnumSwitchMapping$1[platform.ordinal()];
        FeatureList.Item item = null;
        if (i == 1) {
            int i2 = product == null ? -1 : WhenMappings.$EnumSwitchMapping$2[product.ordinal()];
            if (i2 == 2 || i2 == 3) {
                item = new FeatureList.Item(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13752getFeesTableBullet2TitleManagedPortfoliosJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13750getFeesTableBullet2TextManagedPortfoliosJxLJQgU(), new MfSParam[0]), null, HugeIcons.INSTANCE.getIcon("coins-01"), null, 20, null);
            }
        } else if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        itemArr[1] = item;
        itemArr[2] = new FeatureList.Item(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13756getFeesTableBullet3TitleManagedPortfoliosJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13754getFeesTableBullet3TextManagedPortfoliosJxLJQgU(), new MfSParam[0]), null, HugeIcons.INSTANCE.getIcon("tick-02"), null, 20, null);
        itemArr[3] = new FeatureList.Item(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13760getFeesTableBullet4TitleManagedPortfoliosJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13758getFeesTableBullet4TextManagedPortfoliosJxLJQgU(), new MfSParam[0]), null, HugeIcons.INSTANCE.getIcon("book-open-01"), null, 20, null);
        return new FeesTableBottomSheet.FeaturesData(m12700smithersCeaDx_A, CollectionsKt.listOfNotNull((Object[]) itemArr));
    }

    private final FeesTableBottomSheet getFeesTableBottomSheet(Context context, FeesTableBottomSheet.BottomSheetData data) {
        ComposableLambda composableLambda;
        String headingTitle = data.getHeadingTitle();
        String headingSubtitle = data.getHeadingSubtitle();
        String title = data.getTitle();
        String subtitle = data.getSubtitle();
        List<FeesTableBottomSheet.TableData> tables = data.getTables();
        List<UiModelTag> tags = data.getTags();
        final FeesTableBottomSheet.CustomContent customContent = data.getCustomContent();
        if (customContent instanceof FeesTableBottomSheet.CustomContent.CustodyFeeData) {
            composableLambda = ComposableLambdaKt.composableLambdaInstance(1528678978, true, new Function2() { // from class: com.moneyfarm.domain.fees.FeesUtils$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit feesTableBottomSheet$lambda$7;
                    feesTableBottomSheet$lambda$7 = FeesUtils.getFeesTableBottomSheet$lambda$7(FeesTableBottomSheet.CustomContent.this, (Composer) obj, ((Integer) obj2).intValue());
                    return feesTableBottomSheet$lambda$7;
                }
            });
        } else {
            if (customContent != null) {
                throw new NoWhenBranchMatchedException();
            }
            composableLambda = null;
        }
        return new FeesTableBottomSheet(context, headingTitle, headingSubtitle, title, subtitle, tables, tags, 0, composableLambda, 128, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getFeesTableBottomSheet$lambda$7(FeesTableBottomSheet.CustomContent customContent, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C189@9015L258:FeesUtils.kt#w7hzw2");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1528678978, i, -1, "com.moneyfarm.domain.fees.FeesUtils.getFeesTableBottomSheet.<anonymous> (FeesUtils.kt:189)");
            }
            CustodyFeeContentKt.CustodyFeeContent((FeesTableBottomSheet.CustomContent.CustodyFeeData) customContent, PaddingKt.m1225paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 0.0f, 0.0f, 13, null), composer, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public final void showFeesBottomSheet(Fragment fragment, FeesTableBottomSheet.BottomSheetData data) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(data, "data");
        Context requireContext = fragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        FeesTableBottomSheet feesTableBottomSheet = getFeesTableBottomSheet(requireContext, data);
        final BottomSheetWrapContentDialog show = feesTableBottomSheet.show(fragment);
        ButtonSimple bottomSheetCta = feesTableBottomSheet.getBottomSheetCta();
        ButtonSimple.setText$default(bottomSheetCta, data.getCta(), false, 2, null);
        bottomSheetCta.setStyle(ButtonSimple.Style.Secondary.INSTANCE);
        bottomSheetCta.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.domain.fees.FeesUtils$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BottomSheetWrapContentDialog.this.dismiss();
            }
        });
    }

    public final void showFeesBottomSheet(Context context, FeesTableBottomSheet.BottomSheetData data) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        FeesTableBottomSheet feesTableBottomSheet = getFeesTableBottomSheet(context, data);
        final BottomSheetWrapContentDialog show = feesTableBottomSheet.show(context);
        ButtonSimple bottomSheetCta = feesTableBottomSheet.getBottomSheetCta();
        ButtonSimple.setText$default(bottomSheetCta, data.getCta(), false, 2, null);
        bottomSheetCta.setStyle(ButtonSimple.Style.Secondary.INSTANCE);
        bottomSheetCta.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.domain.fees.FeesUtils$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FeesUtils.showFeesBottomSheet$lambda$11$lambda$10(BottomSheetWrapContentDialog.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showFeesBottomSheet$lambda$11$lambda$10(BottomSheetWrapContentDialog bottomSheetWrapContentDialog, View view) {
        if (bottomSheetWrapContentDialog != null) {
            bottomSheetWrapContentDialog.dismiss();
        }
    }

    public final View getFeesBottomSheetContent(Context context, FeesTableBottomSheet.BottomSheetData data, PermissionsRequester permissionsRequester, final Function0<Unit> onDismiss) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(permissionsRequester, "permissionsRequester");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        FeesTableBottomSheet feesTableBottomSheet = getFeesTableBottomSheet(context, data);
        ButtonSimple bottomSheetCta = feesTableBottomSheet.getBottomSheetCta();
        ButtonSimple.setText$default(bottomSheetCta, data.getCta(), false, 2, null);
        bottomSheetCta.setStyle(ButtonSimple.Style.Secondary.INSTANCE);
        bottomSheetCta.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.domain.fees.FeesUtils$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Function0.this.invoke();
            }
        });
        return feesTableBottomSheet.getRootView(permissionsRequester);
    }
}
