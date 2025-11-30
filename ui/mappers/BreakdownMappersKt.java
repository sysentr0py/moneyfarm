package com.moneyfarm.ui.mappers;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.mappers.portfolio.AssetClassPublicIdMapper;
import com.moneyfarm.domain.DomainmodelExtensionsKt;
import com.moneyfarm.domain.FloatExtensions;
import com.moneyfarm.domain.entities.portfolio.PortfolioAssetClassEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioCommons;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.ui.portfolio.PortfolioAssetBreakdownView;
import com.moneyfarm.ui.portfolio.PortfolioDetailedAssetBreakdownView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BreakdownMappers.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0016\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0001\u001a\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00050\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0001¨\u0006\u0006"}, d2 = {"toDetailedBreakdownItemUI", "", "Lcom/moneyfarm/ui/portfolio/PortfolioDetailedAssetBreakdownView$ItemUI;", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioAssetClassEntity;", "toBreakdownItemUI", "Lcom/moneyfarm/ui/portfolio/PortfolioAssetBreakdownView$ItemUI;", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class BreakdownMappersKt {
    /* JADX WARN: Multi-variable type inference failed */
    public static final List<PortfolioDetailedAssetBreakdownView.ItemUI> toDetailedBreakdownItemUI(List<PortfolioAssetClassEntity> list) {
        PortfolioAssetClassEntity portfolioAssetClassEntity;
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<PortfolioAssetClassEntity> list2 = list;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list2.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            PortfolioAssetClassEntity portfolioAssetClassEntity2 = (PortfolioAssetClassEntity) it.next();
            portfolioAssetClassEntity = Intrinsics.areEqual(portfolioAssetClassEntity2.getId(), PortfolioCommons.Asset.Cash.getId()) ? null : PortfolioAssetClassEntity.copy$default(portfolioAssetClassEntity2, null, Float.valueOf(FloatExtensions.INSTANCE.round(portfolioAssetClassEntity2.getWeight().floatValue(), 2)), null, 5, null);
            if (portfolioAssetClassEntity != null) {
                arrayList.add(portfolioAssetClassEntity);
            }
        }
        List mutableList = CollectionsKt.toMutableList((Collection) arrayList);
        Iterator<T> it2 = list2.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            if (Intrinsics.areEqual(((PortfolioAssetClassEntity) next).getId(), PortfolioCommons.Asset.Cash.getId())) {
                portfolioAssetClassEntity = next;
                break;
            }
        }
        PortfolioAssetClassEntity portfolioAssetClassEntity3 = portfolioAssetClassEntity;
        int i = 10;
        if (portfolioAssetClassEntity3 != null) {
            FloatExtensions floatExtensions = FloatExtensions.INSTANCE;
            List list3 = mutableList;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
            Iterator it3 = list3.iterator();
            while (it3.hasNext()) {
                arrayList2.add(Float.valueOf(((PortfolioAssetClassEntity) it3.next()).getWeight().floatValue()));
            }
            PortfolioAssetClassEntity copy$default = PortfolioAssetClassEntity.copy$default(portfolioAssetClassEntity3, null, Float.valueOf(floatExtensions.round(1.0f - CollectionsKt.sumOfFloat(arrayList2), 2)), null, 5, null);
            if (copy$default != null) {
                mutableList.add(copy$default);
            }
        }
        PortfolioCommons.Category[] values = PortfolioCommons.Category.values();
        ArrayList arrayList3 = new ArrayList(values.length);
        int length = values.length;
        int i2 = 0;
        int i3 = 0;
        while (i3 < length) {
            PortfolioCommons.Category category = values[i3];
            String smithers = MfS.INSTANCE.smithers("assetclass.category." + category.getId() + ".title", new MfSParam[i2]);
            int colorRes = DomainmodelExtensionsKt.getColorRes(category);
            ArrayList arrayList4 = new ArrayList();
            for (Object obj : mutableList) {
                if (Intrinsics.areEqual(PortfolioCommons.INSTANCE.getAssetCategory(((PortfolioAssetClassEntity) obj).getId()), category.getId())) {
                    arrayList4.add(obj);
                }
            }
            ArrayList<PortfolioAssetClassEntity> arrayList5 = arrayList4;
            ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList5, i));
            for (PortfolioAssetClassEntity portfolioAssetClassEntity4 : arrayList5) {
                String mapFrom = new AssetClassPublicIdMapper().mapFrom(portfolioAssetClassEntity4.getId());
                PortfolioCommons.Asset asset = PortfolioCommons.Asset.INSTANCE.asset(portfolioAssetClassEntity4.getId());
                arrayList6.add(new PortfolioDetailedAssetBreakdownView.ItemUI.SubItem(portfolioAssetClassEntity4.getId(), portfolioAssetClassEntity4.getWeight().floatValue(), MfS.INSTANCE.smithers("assetclass." + mapFrom + ".title", new MfSParam[0]), MfS.INSTANCE.smithers("assetclass." + mapFrom + ".body", new MfSParam[0]), DomainmodelExtensionsKt.getColorRes(asset)));
                i2 = 0;
                values = values;
                mutableList = mutableList;
            }
            arrayList3.add(new PortfolioDetailedAssetBreakdownView.ItemUI(smithers, colorRes, arrayList6));
            i3++;
            mutableList = mutableList;
            i = 10;
        }
        return arrayList3;
    }

    public static final List<PortfolioAssetBreakdownView.ItemUI> toBreakdownItemUI(List<PortfolioAssetClassEntity> list) {
        Object obj;
        PortfolioAssetBreakdownView.ItemUI itemUI;
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<PortfolioAssetClassEntity> list2 = list;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list2.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            PortfolioAssetClassEntity portfolioAssetClassEntity = (PortfolioAssetClassEntity) it.next();
            PortfolioAssetClassEntity copy$default = Intrinsics.areEqual(portfolioAssetClassEntity.getId(), PortfolioCommons.Asset.Cash.getId()) ? null : PortfolioAssetClassEntity.copy$default(portfolioAssetClassEntity, null, Float.valueOf(FloatExtensions.INSTANCE.round(portfolioAssetClassEntity.getWeight().floatValue(), 2)), null, 5, null);
            if (copy$default != null) {
                arrayList.add(copy$default);
            }
        }
        List mutableList = CollectionsKt.toMutableList((Collection) arrayList);
        Iterator<T> it2 = list2.iterator();
        while (true) {
            if (!it2.hasNext()) {
                obj = null;
                break;
            }
            obj = it2.next();
            if (Intrinsics.areEqual(((PortfolioAssetClassEntity) obj).getId(), PortfolioCommons.Asset.Cash.getId())) {
                break;
            }
        }
        PortfolioAssetClassEntity portfolioAssetClassEntity2 = (PortfolioAssetClassEntity) obj;
        int i = 10;
        if (portfolioAssetClassEntity2 != null) {
            FloatExtensions floatExtensions = FloatExtensions.INSTANCE;
            List list3 = mutableList;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
            Iterator it3 = list3.iterator();
            while (it3.hasNext()) {
                arrayList2.add(Float.valueOf(((PortfolioAssetClassEntity) it3.next()).getWeight().floatValue()));
            }
            PortfolioAssetClassEntity copy$default2 = PortfolioAssetClassEntity.copy$default(portfolioAssetClassEntity2, null, Float.valueOf(floatExtensions.round(1.0f - CollectionsKt.sumOfFloat(arrayList2), 2)), null, 5, null);
            if (copy$default2 != null) {
                mutableList.add(copy$default2);
            }
        }
        PortfolioCommons.Category[] values = PortfolioCommons.Category.values();
        ArrayList arrayList3 = new ArrayList();
        int length = values.length;
        int i2 = 0;
        while (i2 < length) {
            PortfolioCommons.Category category = values[i2];
            ArrayList arrayList4 = new ArrayList();
            for (Object obj2 : mutableList) {
                if (Intrinsics.areEqual(PortfolioCommons.INSTANCE.getAssetCategory(((PortfolioAssetClassEntity) obj2).getId()), category.getId())) {
                    arrayList4.add(obj2);
                }
            }
            ArrayList arrayList5 = arrayList4;
            if (arrayList5.isEmpty()) {
                itemUI = null;
            } else {
                FloatExtensions floatExtensions2 = FloatExtensions.INSTANCE;
                ArrayList arrayList6 = arrayList5;
                ArrayList arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList6, i));
                Iterator it4 = arrayList6.iterator();
                while (it4.hasNext()) {
                    arrayList7.add(Float.valueOf(((PortfolioAssetClassEntity) it4.next()).getWeight().floatValue()));
                }
                float round = floatExtensions2.round(CollectionsKt.sumOfFloat(arrayList7), 2);
                itemUI = new PortfolioAssetBreakdownView.ItemUI(category.getId(), round, MfS.INSTANCE.smithers("assetclass.category." + category.getId() + ".title", new MfSParam[0]), MfS.INSTANCE.smithers("assetclass.category." + category.getId() + ".body", new MfSParam[0]), DomainmodelExtensionsKt.getColorRes(category));
            }
            if (itemUI != null) {
                arrayList3.add(itemUI);
            }
            i2++;
            i = 10;
        }
        return arrayList3;
    }
}
