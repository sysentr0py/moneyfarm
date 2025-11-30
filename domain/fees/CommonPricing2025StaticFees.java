package com.moneyfarm.domain.fees;

import androidx.compose.material.MenuKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.core.interactors.fees.GetStaticFeesUseCase;
import com.moneyfarm.dialogs.bottomsheets.FeesTableBottomSheet;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.domain.entities.fees.StaticFeesEntity;
import com.moneyfarm.domain.entities.product.InvestmentAllocationEntity;
import com.moneyfarm.domain.entities.product.InvestmentStyleEntity;
import com.moneyfarm.domain.entities.product.ProductEntity;
import com.moneyfarm.domain.fees.FeesUtils;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.instrument.InstrumentUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: CommonPricing2025StaticFees.kt */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J0\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012J8\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012J\f\u0010\u0016\u001a\u0004\u0018\u00010\u0012*\u00020\u0017J\f\u0010\u0018\u001a\u00020\u0012*\u00020\u0017H\u0002J$\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a*\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u001c\u001a\u00020\u001dH\u0002J#\u0010\u001e\u001a\u00020\u001b*\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lcom/moneyfarm/domain/fees/CommonPricing2025StaticFees;", "", "<init>", "()V", "custodyFeeData", "Lcom/moneyfarm/dialogs/bottomsheets/FeesTableBottomSheet$CustomContent$CustodyFeeData;", "table", "Lcom/moneyfarm/domain/entities/fees/StaticFeesEntity;", "getWizardFeesData", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/moneyfarm/domain/fees/FeesUtils$FeesUI;", "platform", "Lcom/moneyfarm/domain/entities/PlatformEntity;", "getStaticFeesUseCase", "Lcom/moneyfarm/core/interactors/fees/GetStaticFeesUseCase;", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "productId", "", "getBottomSheetData", "product", "Lcom/moneyfarm/domain/entities/product/ProductEntity;", "itemCaption", "Lcom/moneyfarm/domain/entities/fees/StaticFeesEntity$Custody;", "itemValue", "toTables", "", "Lcom/moneyfarm/dialogs/bottomsheets/FeesTableBottomSheet$TableData;", "isSippV2", "", "toTable", "Lcom/moneyfarm/domain/entities/fees/StaticFeesEntity$Fee;", "selectorLabelKey", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "footerLabelKey", "toTable-4p-KVLw", "(Lcom/moneyfarm/domain/entities/fees/StaticFeesEntity$Fee;Ljava/lang/String;Ljava/lang/String;)Lcom/moneyfarm/dialogs/bottomsheets/FeesTableBottomSheet$TableData;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class CommonPricing2025StaticFees {
    public static final int $stable = 0;
    public static final CommonPricing2025StaticFees INSTANCE = new CommonPricing2025StaticFees();

    /* compiled from: CommonPricing2025StaticFees.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[StaticFeesEntity.Frequency.values().length];
            try {
                iArr[StaticFeesEntity.Frequency.Monthly.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private CommonPricing2025StaticFees() {
    }

    public final FeesTableBottomSheet.CustomContent.CustodyFeeData custodyFeeData(StaticFeesEntity table) {
        Intrinsics.checkNotNullParameter(table, "table");
        return new FeesTableBottomSheet.CustomContent.CustodyFeeData(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13733getFeesCustodyTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13731getFeesCustodyItemTitleJxLJQgU(), new MfSParam[0]), itemCaption(table.getCustody()), itemValue(table.getCustody()), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13729getFeesCustodyFooterJxLJQgU(), new MfSParam[0]));
    }

    public static /* synthetic */ StateFlow getWizardFeesData$default(CommonPricing2025StaticFees commonPricing2025StaticFees, PlatformEntity platformEntity, GetStaticFeesUseCase getStaticFeesUseCase, CoroutineScope coroutineScope, String str, int i, Object obj) {
        if ((i & 8) != 0) {
            str = null;
        }
        return commonPricing2025StaticFees.getWizardFeesData(platformEntity, getStaticFeesUseCase, coroutineScope, str);
    }

    public final StateFlow<FeesUtils.FeesUI> getWizardFeesData(PlatformEntity platform, GetStaticFeesUseCase getStaticFeesUseCase, CoroutineScope coroutineScope, String productId) {
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(getStaticFeesUseCase, "getStaticFeesUseCase");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(new FeesUtils.FeesUI.Loading(false));
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new CommonPricing2025StaticFees$getWizardFeesData$1$1(productId, platform, getStaticFeesUseCase, MutableStateFlow, null), 3, null);
        return MutableStateFlow;
    }

    public static /* synthetic */ StateFlow getBottomSheetData$default(CommonPricing2025StaticFees commonPricing2025StaticFees, ProductEntity productEntity, PlatformEntity platformEntity, GetStaticFeesUseCase getStaticFeesUseCase, CoroutineScope coroutineScope, String str, int i, Object obj) {
        if ((i & 16) != 0) {
            str = null;
        }
        return commonPricing2025StaticFees.getBottomSheetData(productEntity, platformEntity, getStaticFeesUseCase, coroutineScope, str);
    }

    public final StateFlow<FeesUtils.FeesUI> getBottomSheetData(ProductEntity product, PlatformEntity platform, GetStaticFeesUseCase getStaticFeesUseCase, CoroutineScope coroutineScope, String productId) {
        Intrinsics.checkNotNullParameter(product, "product");
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(getStaticFeesUseCase, "getStaticFeesUseCase");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(new FeesUtils.FeesUI.Loading(false));
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new CommonPricing2025StaticFees$getBottomSheetData$1$1(getStaticFeesUseCase, platform, MutableStateFlow, Intrinsics.areEqual(productId, ProductEntity.SIPPDiscretionaryV2.getKey()), product, null), 3, null);
        return MutableStateFlow;
    }

    public final String itemCaption(StaticFeesEntity.Custody custody) {
        String formatAmount;
        Intrinsics.checkNotNullParameter(custody, "<this>");
        StaticFeesEntity.MinimumFlatAmount minimumFlatAmount = custody.getMinimumFlatAmount();
        if (minimumFlatAmount == null || (formatAmount = FeesUtils.INSTANCE.formatAmount(Double.valueOf(minimumFlatAmount.getAmount()), true)) == null) {
            return null;
        }
        if (WhenMappings.$EnumSwitchMapping$0[custody.getFrequency().ordinal()] != 1) {
            throw new NoWhenBranchMatchedException();
        }
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13730getFeesCustodyItemSubtitleJxLJQgU(), new MfSParam(MfSParam.Key.Value.INSTANCE, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13732getFeesCustodyItemValueMonthlyJxLJQgU(), new MfSParam(MfSParam.Key.Value.INSTANCE, formatAmount))));
    }

    private final String itemValue(StaticFeesEntity.Custody custody) {
        Double rate = custody.getRate();
        Double amount = custody.getAmount();
        if (rate != null) {
            return FeesUtils.INSTANCE.formatPercentage(rate);
        }
        if (amount != null) {
            String formatAmount = FeesUtils.INSTANCE.formatAmount(amount, true);
            if (WhenMappings.$EnumSwitchMapping$0[custody.getFrequency().ordinal()] == 1) {
                return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13732getFeesCustodyItemValueMonthlyJxLJQgU(), new MfSParam(MfSParam.Key.Value.INSTANCE, formatAmount));
            }
            throw new NoWhenBranchMatchedException();
        }
        return InstrumentUtils.INSTRUMENT_VALUE_PLACEHOLDER;
    }

    static /* synthetic */ List toTables$default(CommonPricing2025StaticFees commonPricing2025StaticFees, StaticFeesEntity staticFeesEntity, ProductEntity productEntity, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return commonPricing2025StaticFees.toTables(staticFeesEntity, productEntity, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List<FeesTableBottomSheet.TableData> toTables(StaticFeesEntity staticFeesEntity, ProductEntity productEntity, boolean z) {
        FeesTableBottomSheet.TableData tableData;
        Object obj;
        FeesTableBottomSheet.TableData tableData2;
        FeesTableBottomSheet.TableData tableData3;
        Object obj2;
        String m13774getFeesTableFooterCashDiscretionaryJxLJQgU;
        Object obj3;
        String m13777getFeesTableFooterManagedDiscretionaryJxLJQgU;
        FeesTableBottomSheet.TableData[] tableDataArr = new FeesTableBottomSheet.TableData[3];
        Iterator<T> it = staticFeesEntity.getFees().iterator();
        while (true) {
            tableData = null;
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            StaticFeesEntity.Fee fee = (StaticFeesEntity.Fee) obj;
            if (fee.getInvestmentStyle().containsAll(SetsKt.setOf((Object[]) new InvestmentStyleEntity[]{InvestmentStyleEntity.Classic, InvestmentStyleEntity.ESG})) && fee.getAllocationStrategy().contains(InvestmentAllocationEntity.Managed)) {
                break;
            }
        }
        StaticFeesEntity.Fee fee2 = (StaticFeesEntity.Fee) obj;
        if (fee2 != null) {
            String m13791getFeesTableManagedManagedPortfoliosJxLJQgU = MfSSmithersKey.INSTANCE.m13791getFeesTableManagedManagedPortfoliosJxLJQgU();
            if (z) {
                m13777getFeesTableFooterManagedDiscretionaryJxLJQgU = MfSSmithersKey.INSTANCE.m13778getFeesTableFooterManagedDiscretionarySippv2JxLJQgU();
            } else {
                m13777getFeesTableFooterManagedDiscretionaryJxLJQgU = MfSSmithersKey.INSTANCE.m13777getFeesTableFooterManagedDiscretionaryJxLJQgU();
            }
            tableData2 = m11239toTable4pKVLw(fee2, m13791getFeesTableManagedManagedPortfoliosJxLJQgU, m13777getFeesTableFooterManagedDiscretionaryJxLJQgU);
        } else {
            tableData2 = null;
        }
        tableDataArr[0] = tableData2;
        if (!z) {
            Iterator<T> it2 = staticFeesEntity.getFees().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    obj3 = null;
                    break;
                }
                obj3 = it2.next();
                StaticFeesEntity.Fee fee3 = (StaticFeesEntity.Fee) obj3;
                if (fee3.getInvestmentStyle().containsAll(SetsKt.setOf((Object[]) new InvestmentStyleEntity[]{InvestmentStyleEntity.Classic, InvestmentStyleEntity.ESG})) && fee3.getAllocationStrategy().contains(InvestmentAllocationEntity.Fixed)) {
                    break;
                }
            }
            StaticFeesEntity.Fee fee4 = (StaticFeesEntity.Fee) obj3;
            if (fee4 != null) {
                tableData3 = m11239toTable4pKVLw(fee4, MfSSmithersKey.INSTANCE.m13773getFeesTableFixedManagedPortfoliosJxLJQgU(), MfSSmithersKey.INSTANCE.m13776getFeesTableFooterFixedDiscretionaryJxLJQgU());
                tableDataArr[1] = tableData3;
                if (!z) {
                    Iterator<T> it3 = staticFeesEntity.getFees().iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            obj2 = null;
                            break;
                        }
                        obj2 = it3.next();
                        StaticFeesEntity.Fee fee5 = (StaticFeesEntity.Fee) obj2;
                        if (fee5.getInvestmentStyle().containsAll(SetsKt.setOf(InvestmentStyleEntity.Cash)) && fee5.getAllocationStrategy().contains(InvestmentAllocationEntity.Managed)) {
                            break;
                        }
                    }
                    StaticFeesEntity.Fee fee6 = (StaticFeesEntity.Fee) obj2;
                    if (fee6 != null) {
                        if (!CollectionsKt.listOf((Object[]) new ProductEntity[]{ProductEntity.GiaDiscretionary, ProductEntity.IsaDiscretionary}).contains(productEntity) || !FeatureProviders.INSTANCE.isEnabled(new Feature.CreateCashInvestmentStylePortfolio())) {
                            fee6 = null;
                        }
                        if (fee6 != null) {
                            String m13764getFeesTableCashManagedPortfoliosJxLJQgU = MfSSmithersKey.INSTANCE.m13764getFeesTableCashManagedPortfoliosJxLJQgU();
                            if (z) {
                                m13774getFeesTableFooterCashDiscretionaryJxLJQgU = MfSSmithersKey.INSTANCE.m13775getFeesTableFooterCashDiscretionarySippv2JxLJQgU();
                            } else {
                                m13774getFeesTableFooterCashDiscretionaryJxLJQgU = MfSSmithersKey.INSTANCE.m13774getFeesTableFooterCashDiscretionaryJxLJQgU();
                            }
                            tableData = m11239toTable4pKVLw(fee6, m13764getFeesTableCashManagedPortfoliosJxLJQgU, m13774getFeesTableFooterCashDiscretionaryJxLJQgU);
                        }
                    }
                }
                tableDataArr[2] = tableData;
                return CollectionsKt.listOfNotNull((Object[]) tableDataArr);
            }
        }
        tableData3 = null;
        tableDataArr[1] = tableData3;
        if (!z) {
        }
        tableDataArr[2] = tableData;
        return CollectionsKt.listOfNotNull((Object[]) tableDataArr);
    }

    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* renamed from: toTable-4p-KVLw, reason: not valid java name */
    private final FeesTableBottomSheet.TableData m11239toTable4pKVLw(StaticFeesEntity.Fee fee, String str, String str2) {
        double d;
        Iterator it;
        String str3;
        String formatPercentage;
        int i = 0;
        String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(str, new MfSParam[0]);
        List<StaticFeesEntity.Bracket> brackets = fee.getBrackets();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(brackets, 10));
        Iterator it2 = brackets.iterator();
        while (it2.hasNext()) {
            StaticFeesEntity.Bracket bracket = (StaticFeesEntity.Bracket) it2.next();
            double fromAmount = bracket.getFromAmount();
            Double toAmount = bracket.getToAmount();
            double rate = bracket.getRate();
            if (fromAmount <= 0.0d && toAmount == null) {
                str3 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13783getFeesTableItemLabelAllInvestmentsJxLJQgU(), new MfSParam[i]);
                it = it2;
                d = 0.0d;
            } else if (fromAmount > 0.0d || toAmount == null) {
                d = 0.0d;
                if (fromAmount <= 0.0d || toAmount == null) {
                    it = it2;
                    if (fromAmount > 0.0d && toAmount == null) {
                        str3 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13782getFeesTableItemLabelAboveJxLJQgU(), new MfSParam(MfSParam.Key.Value.INSTANCE, FeesUtils.formatAmount$default(FeesUtils.INSTANCE, Double.valueOf(fromAmount), false, 1, null)));
                    } else {
                        str3 = InstrumentUtils.INSTRUMENT_VALUE_PLACEHOLDER;
                    }
                } else {
                    it = it2;
                    str3 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13785getFeesTableItemLabelBetweenJxLJQgU(), new MfSParam(MfSParam.Key.From.INSTANCE, FeesUtils.formatAmount$default(FeesUtils.INSTANCE, Double.valueOf(fromAmount), false, 1, null)), new MfSParam(MfSParam.Key.To.INSTANCE, FeesUtils.formatAmount$default(FeesUtils.INSTANCE, toAmount, false, 1, null)));
                }
            } else {
                MfS.Companion companion = MfS.INSTANCE;
                String m13784getFeesTableItemLabelBelowJxLJQgU = MfSSmithersKey.INSTANCE.m13784getFeesTableItemLabelBelowJxLJQgU();
                MfSParam[] mfSParamArr = new MfSParam[1];
                d = 0.0d;
                mfSParamArr[i] = new MfSParam(MfSParam.Key.Value.INSTANCE, FeesUtils.formatAmount$default(FeesUtils.INSTANCE, toAmount, i, 1, null));
                str3 = companion.m12700smithersCeaDx_A(m13784getFeesTableItemLabelBelowJxLJQgU, mfSParamArr);
                it = it2;
            }
            String str4 = str3;
            if (rate <= d) {
                formatPercentage = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13786getFeesTableItemValueFreeJxLJQgU(), new MfSParam[0]);
            } else {
                formatPercentage = FeesUtils.INSTANCE.formatPercentage(Double.valueOf(rate));
            }
            arrayList.add(new FeesTableBottomSheet.TableData.SectionData.EntryData(str4, formatPercentage, null, 4, null));
            it2 = it;
            i = 0;
        }
        return new FeesTableBottomSheet.TableData(m12700smithersCeaDx_A, CollectionsKt.listOf(new FeesTableBottomSheet.TableData.SectionData("", arrayList)), MfS.INSTANCE.m12700smithersCeaDx_A(str2, new MfSParam[0]), null, null, null, null, MenuKt.InTransitionDuration, null);
    }
}
