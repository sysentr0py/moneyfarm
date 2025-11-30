package com.moneyfarm.sections.packages;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import arrow.core.Tuple4;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.packages.PackageEntity;
import com.moneyfarm.domain.entities.packages.PackageType;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.domain.repository.PackagesRepository;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.composables.MfTag;
import com.moneyfarm.ds.composables.models.Tag;
import com.moneyfarm.i18n.I18n;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.i18n.Platform;
import com.moneyfarm.sections.packages.models.PackagesContentUiState;
import com.moneyfarm.sections.packages.models.PackagesPackageUiState;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: PackagesViewModel.kt */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 #2\u00020\u0001:\u0001#B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u001e\u001a\u00020\u001fJ\u0012\u0010 \u001a\u00020\u0019*\b\u0012\u0004\u0012\u00020\"0!H\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0010\u001a\u0004\u0018\u00010\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00180\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00180\u001b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006$"}, d2 = {"Lcom/moneyfarm/sections/packages/PackagesViewModel;", "Landroidx/lifecycle/ViewModel;", "repository", "Lcom/moneyfarm/domain/repository/PackagesRepository;", "userDataSource", "Lcom/moneyfarm/domain/datasource/UserDataSource;", "<init>", "(Lcom/moneyfarm/domain/repository/PackagesRepository;Lcom/moneyfarm/domain/datasource/UserDataSource;)V", "getRepository", "()Lcom/moneyfarm/domain/repository/PackagesRepository;", "getUserDataSource", "()Lcom/moneyfarm/domain/datasource/UserDataSource;", "title", "", "getTitle", "()Ljava/lang/String;", "currentPackage", "Lcom/moneyfarm/domain/entities/packages/PackageType;", "getCurrentPackage", "()Lcom/moneyfarm/domain/entities/packages/PackageType;", "currentPackage$delegate", "Lkotlin/Lazy;", "_uiStateFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "Lcom/moneyfarm/sections/packages/models/PackagesContentUiState;", "uiStateFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getUiStateFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "fetchPackages", "", "toUiState", "", "Lcom/moneyfarm/domain/entities/packages/PackageEntity;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PackagesViewModel extends ViewModel {
    private final MutableStateFlow<LiveDataResult<PackagesContentUiState>> _uiStateFlow;

    /* renamed from: currentPackage$delegate, reason: from kotlin metadata */
    private final Lazy currentPackage;
    private final PackagesRepository repository;
    private final StateFlow<LiveDataResult<PackagesContentUiState>> uiStateFlow;
    private final UserDataSource userDataSource;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: PackagesViewModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PackageType.values().length];
            try {
                iArr[PackageType.Core.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PackageType.Premium.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PackageType.Private.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PackageType.Undefined.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public PackagesViewModel(PackagesRepository repository, UserDataSource userDataSource) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(userDataSource, "userDataSource");
        this.repository = repository;
        this.userDataSource = userDataSource;
        this.currentPackage = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.sections.packages.PackagesViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                PackageType currentPackage_delegate$lambda$1;
                currentPackage_delegate$lambda$1 = PackagesViewModel.currentPackage_delegate$lambda$1(PackagesViewModel.this);
                return currentPackage_delegate$lambda$1;
            }
        });
        MutableStateFlow<LiveDataResult<PackagesContentUiState>> MutableStateFlow = StateFlowKt.MutableStateFlow(new LiveDataResult.Loading(false, null, 3, null));
        this._uiStateFlow = MutableStateFlow;
        this.uiStateFlow = FlowKt.asStateFlow(MutableStateFlow);
    }

    public final PackagesRepository getRepository() {
        return this.repository;
    }

    public final UserDataSource getUserDataSource() {
        return this.userDataSource;
    }

    public final String getTitle() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14536getPackagesTitleJxLJQgU(), new MfSParam[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PackageType currentPackage_delegate$lambda$1(PackagesViewModel packagesViewModel) {
        UserEntity.CustomerPackage customerPackage;
        UserEntity cachedUserEntity = packagesViewModel.userDataSource.getCachedUserEntity();
        PackageType customerPackage2 = (cachedUserEntity == null || (customerPackage = cachedUserEntity.getCustomerPackage()) == null) ? null : customerPackage.getCustomerPackage();
        if (FeatureProviders.INSTANCE.isEnabled(new Feature.Pricing2025ActivePackage())) {
            return customerPackage2;
        }
        return null;
    }

    private final PackageType getCurrentPackage() {
        return (PackageType) this.currentPackage.getValue();
    }

    public final StateFlow<LiveDataResult<PackagesContentUiState>> getUiStateFlow() {
        return this.uiStateFlow;
    }

    public final void fetchPackages() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new PackagesViewModel$fetchPackages$1(this, null), 3, null);
    }

    private static final PackagesPackageUiState.Benefit toUiState$lambda$6$benefitItem(int i, boolean z) {
        Pair pair;
        if (i == 1) {
            pair = TuplesKt.to(MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m14499getPackagesPageBenefitsListItems1TitleJxLJQgU()), MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m14498getPackagesPageBenefitsListItems1SubtitleJxLJQgU()));
        } else if (i == 2) {
            pair = TuplesKt.to(MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m14501getPackagesPageBenefitsListItems2TitleJxLJQgU()), MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m14500getPackagesPageBenefitsListItems2SubtitleJxLJQgU()));
        } else if (i == 3) {
            pair = TuplesKt.to(MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m14503getPackagesPageBenefitsListItems3TitleJxLJQgU()), MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m14502getPackagesPageBenefitsListItems3SubtitleJxLJQgU()));
        } else if (i == 4) {
            pair = TuplesKt.to(MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m14505getPackagesPageBenefitsListItems4TitleJxLJQgU()), MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m14504getPackagesPageBenefitsListItems4SubtitleJxLJQgU()));
        } else if (i == 5) {
            pair = TuplesKt.to(MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m14507getPackagesPageBenefitsListItems5TitleJxLJQgU()), MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m14506getPackagesPageBenefitsListItems5SubtitleJxLJQgU()));
        } else {
            throw new IllegalArgumentException("Invalid benefit item index: " + i);
        }
        String m12710unboximpl = ((MfSSmithersKey) pair.component1()).m12710unboximpl();
        String m12710unboximpl2 = ((MfSSmithersKey) pair.component2()).m12710unboximpl();
        String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(m12710unboximpl, new MfSParam[0]);
        String m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(m12710unboximpl2, new MfSParam[0]);
        HugeIcons icon = HugeIcons.INSTANCE.getIcon("checkmark-circle-02");
        if (!z) {
            icon = null;
        }
        if (icon == null) {
            icon = HugeIcons.INSTANCE.getIcon("square-lock-01");
        }
        return new PackagesPackageUiState.Benefit(m12700smithersCeaDx_A, m12700smithersCeaDx_A2, icon, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x01fe A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final PackagesContentUiState toUiState(List<PackageEntity> list) {
        Tuple4 tuple4;
        char c;
        int i;
        PackagesPackageUiState packagesPackageUiState;
        Intrinsics.checkNotNullParameter(list, "<this>");
        int i2 = 0;
        String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14532getPackagesPageFaqsTitleJxLJQgU(), new MfSParam[0]);
        int i3 = 3;
        int i4 = 1;
        int i5 = 2;
        List listOf = CollectionsKt.listOf((Object[]) new PackagesPackageUiState.Faq[]{new PackagesPackageUiState.Faq.Question(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14528getPackagesPageFaqsQuestion1JxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14526getPackagesPageFaqsAnswer1JxLJQgU(), new MfSParam[0])), new PackagesPackageUiState.Faq.Question(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14529getPackagesPageFaqsQuestion2JxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14527getPackagesPageFaqsAnswer2JxLJQgU(), new MfSParam[0])), new PackagesPackageUiState.Faq.ReadMore(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14530getPackagesPageFaqsReadMoreJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14531getPackagesPageFaqsReadMoreLinkJxLJQgU(), new MfSParam[0]))});
        String m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14533getPackagesPageTitleJxLJQgU(), new MfSParam[0]);
        ArrayList arrayList = new ArrayList();
        for (PackageEntity packageEntity : list) {
            int i6 = WhenMappings.$EnumSwitchMapping$0[packageEntity.getType().ordinal()];
            if (i6 == i4) {
                String m12700smithersCeaDx_A3 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14496getPackagesCoreJxLJQgU(), new MfSParam[i2]);
                String aumRange = INSTANCE.aumRange(packageEntity.getFromAmount(), packageEntity.getToAmount());
                Integer valueOf = Integer.valueOf(R.drawable.illustration_packages_core);
                PackagesPackageUiState.Benefit[] benefitArr = new PackagesPackageUiState.Benefit[4];
                benefitArr[i2] = toUiState$lambda$6$benefitItem(i4, i4);
                benefitArr[i4] = toUiState$lambda$6$benefitItem(i5, i4);
                benefitArr[i5] = toUiState$lambda$6$benefitItem(i3, i2);
                benefitArr[i3] = toUiState$lambda$6$benefitItem(4, i2);
                tuple4 = new Tuple4(m12700smithersCeaDx_A3, aumRange, valueOf, CollectionsKt.listOf((Object[]) benefitArr));
            } else if (i6 == i5) {
                String m12700smithersCeaDx_A4 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14534getPackagesPremiumJxLJQgU(), new MfSParam[i2]);
                String aumRange2 = INSTANCE.aumRange(packageEntity.getFromAmount(), packageEntity.getToAmount());
                Integer valueOf2 = Integer.valueOf(R.drawable.illustration_packages_premium);
                PackagesPackageUiState.Benefit[] benefitArr2 = new PackagesPackageUiState.Benefit[4];
                benefitArr2[i2] = toUiState$lambda$6$benefitItem(i4, i4);
                benefitArr2[i4] = toUiState$lambda$6$benefitItem(i5, i4);
                benefitArr2[i5] = toUiState$lambda$6$benefitItem(i3, i4);
                benefitArr2[i3] = toUiState$lambda$6$benefitItem(4, i2);
                tuple4 = new Tuple4(m12700smithersCeaDx_A4, aumRange2, valueOf2, CollectionsKt.listOf((Object[]) benefitArr2));
            } else if (i6 == i3) {
                String m12700smithersCeaDx_A5 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14535getPackagesPrivateJxLJQgU(), new MfSParam[i2]);
                String aumRange3 = INSTANCE.aumRange(packageEntity.getFromAmount(), packageEntity.getToAmount());
                Integer valueOf3 = Integer.valueOf(R.drawable.illustration_packages_private);
                PackagesPackageUiState.Benefit[] benefitArr3 = new PackagesPackageUiState.Benefit[4];
                benefitArr3[i2] = toUiState$lambda$6$benefitItem(i4, i4);
                benefitArr3[i4] = toUiState$lambda$6$benefitItem(i5, i4);
                benefitArr3[i5] = toUiState$lambda$6$benefitItem(4, i4);
                benefitArr3[i3] = toUiState$lambda$6$benefitItem(5, i4);
                tuple4 = new Tuple4(m12700smithersCeaDx_A5, aumRange3, valueOf3, CollectionsKt.listOf((Object[]) benefitArr3));
            } else {
                if (i6 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                packagesPackageUiState = null;
                c = i2;
                i = i5;
                if (packagesPackageUiState == null) {
                    arrayList.add(packagesPackageUiState);
                }
                i5 = i;
                i2 = c;
                i3 = 3;
                i4 = 1;
            }
            String str = (String) tuple4.component1();
            String str2 = (String) tuple4.component2();
            int intValue = ((Number) tuple4.component3()).intValue();
            List list2 = (List) tuple4.component4();
            MfS.Companion companion = MfS.INSTANCE;
            c = i2;
            String m14508getPackagesPageBenefitsListTitleJxLJQgU = MfSSmithersKey.INSTANCE.m14508getPackagesPageBenefitsListTitleJxLJQgU();
            MfSParam[] mfSParamArr = new MfSParam[i4];
            mfSParamArr[c] = new MfSParam(MfSParam.Key.Package.INSTANCE, str);
            i = 2;
            packagesPackageUiState = new PackagesPackageUiState(str, str2, intValue, companion.m12700smithersCeaDx_A(m14508getPackagesPageBenefitsListTitleJxLJQgU, mfSParamArr), list2, m12700smithersCeaDx_A, listOf, toUiState$lambda$6$getTags(this, packageEntity.getType()), packageEntity.getType());
            if (packagesPackageUiState == null) {
            }
            i5 = i;
            i2 = c;
            i3 = 3;
            i4 = 1;
        }
        int i7 = i2;
        int i8 = i5;
        ArrayList arrayList2 = arrayList;
        PackageType currentPackage = getCurrentPackage();
        int i9 = currentPackage == null ? -1 : WhenMappings.$EnumSwitchMapping$0[currentPackage.ordinal()];
        return new PackagesContentUiState(m12700smithersCeaDx_A2, arrayList2, i9 != i8 ? i9 != 3 ? i7 : i8 : 1);
    }

    private static final List<Tag> toUiState$lambda$6$getTags(PackagesViewModel packagesViewModel, PackageType packageType) {
        List createListBuilder = CollectionsKt.createListBuilder();
        if (packagesViewModel.getCurrentPackage() == packageType) {
            createListBuilder.add(new Tag(MfTag.Style.Positive, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14497getPackagesPackageActiveBadgeJxLJQgU(), new MfSParam[0]), null, 4, null));
        }
        return CollectionsKt.build(createListBuilder);
    }

    /* compiled from: PackagesViewModel.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0007¨\u0006\t"}, d2 = {"Lcom/moneyfarm/sections/packages/PackagesViewModel$Companion;", "", "<init>", "()V", "aumRange", "", "from", "Ljava/math/BigDecimal;", TypedValues.TransitionType.S_TO, "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String aumRange(BigDecimal from, BigDecimal to) {
            String str;
            MfSParam.Key.ValuesToShow.Entry entry;
            Intrinsics.checkNotNullParameter(from, "from");
            MfS.Companion companion = MfS.INSTANCE;
            String m14495getPackagesAumRangeJxLJQgU = MfSSmithersKey.INSTANCE.m14495getPackagesAumRangeJxLJQgU();
            MfSParam[] mfSParamArr = new MfSParam[3];
            mfSParamArr[0] = new MfSParam(MfSParam.Key.ValueFrom.INSTANCE, MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, from.doubleValue(), false, false, (String) null, I18n.INSTANCE.getPlatformData().getPlatform() == Platform.UK, 12, (Object) null));
            MfSParam.Key.ValueTo valueTo = MfSParam.Key.ValueTo.INSTANCE;
            if (to != null) {
                str = MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, to.doubleValue(), false, false, (String) null, I18n.INSTANCE.getPlatformData().getPlatform() == Platform.UK, 12, (Object) null);
            } else {
                str = null;
            }
            mfSParamArr[1] = new MfSParam(valueTo, str);
            MfSParam.Key.ValuesToShow valuesToShow = MfSParam.Key.ValuesToShow.INSTANCE;
            if (to == null) {
                entry = MfSParam.Key.ValuesToShow.Entry.From;
            } else {
                entry = from.signum() == 0 ? MfSParam.Key.ValuesToShow.Entry.To : MfSParam.Key.ValuesToShow.Entry.Both;
            }
            mfSParamArr[2] = new MfSParam(valuesToShow, entry.getValue());
            return companion.m12700smithersCeaDx_A(m14495getPackagesAumRangeJxLJQgU, mfSParamArr);
        }
    }
}
