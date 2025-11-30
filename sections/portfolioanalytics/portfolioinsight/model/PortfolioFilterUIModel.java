package com.moneyfarm.sections.portfolioanalytics.portfolioinsight.model;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.account.AccountEntity;
import io.sentry.protocol.Request;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioFilterUIModel.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J)\u0010\u0016\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00112\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001c"}, d2 = {"Lcom/moneyfarm/sections/portfolioanalytics/portfolioinsight/model/PortfolioFilterUIModel;", "", "userSelectedIds", "", "", "availablePortfolios", "", "Lcom/moneyfarm/domain/entities/account/AccountEntity$PortfolioPreview;", "<init>", "(Ljava/util/Set;Ljava/util/List;)V", "getUserSelectedIds", "()Ljava/util/Set;", "getAvailablePortfolios", "()Ljava/util/List;", "actualSelectedIds", "getActualSelectedIds", "allPortfoliosSelected", "", "getAllPortfoliosSelected", "()Z", "component1", "component2", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class PortfolioFilterUIModel {
    public static final int $stable = 8;
    private final Set<String> actualSelectedIds;
    private final boolean allPortfoliosSelected;
    private final List<AccountEntity.PortfolioPreview> availablePortfolios;
    private final Set<String> userSelectedIds;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PortfolioFilterUIModel copy$default(PortfolioFilterUIModel portfolioFilterUIModel, Set set, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            set = portfolioFilterUIModel.userSelectedIds;
        }
        if ((i & 2) != 0) {
            list = portfolioFilterUIModel.availablePortfolios;
        }
        return portfolioFilterUIModel.copy(set, list);
    }

    public final Set<String> component1() {
        return this.userSelectedIds;
    }

    public final List<AccountEntity.PortfolioPreview> component2() {
        return this.availablePortfolios;
    }

    public final PortfolioFilterUIModel copy(Set<String> userSelectedIds, List<AccountEntity.PortfolioPreview> availablePortfolios) {
        Intrinsics.checkNotNullParameter(userSelectedIds, "userSelectedIds");
        Intrinsics.checkNotNullParameter(availablePortfolios, "availablePortfolios");
        return new PortfolioFilterUIModel(userSelectedIds, availablePortfolios);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PortfolioFilterUIModel)) {
            return false;
        }
        PortfolioFilterUIModel portfolioFilterUIModel = (PortfolioFilterUIModel) other;
        return Intrinsics.areEqual(this.userSelectedIds, portfolioFilterUIModel.userSelectedIds) && Intrinsics.areEqual(this.availablePortfolios, portfolioFilterUIModel.availablePortfolios);
    }

    public int hashCode() {
        return (this.userSelectedIds.hashCode() * 31) + this.availablePortfolios.hashCode();
    }

    public String toString() {
        return "PortfolioFilterUIModel(userSelectedIds=" + this.userSelectedIds + ", availablePortfolios=" + this.availablePortfolios + ")";
    }

    public PortfolioFilterUIModel(Set<String> userSelectedIds, List<AccountEntity.PortfolioPreview> availablePortfolios) {
        Intrinsics.checkNotNullParameter(userSelectedIds, "userSelectedIds");
        Intrinsics.checkNotNullParameter(availablePortfolios, "availablePortfolios");
        this.userSelectedIds = userSelectedIds;
        this.availablePortfolios = availablePortfolios;
        Set<String> set = userSelectedIds;
        if (set.isEmpty()) {
            List<AccountEntity.PortfolioPreview> list = availablePortfolios;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((AccountEntity.PortfolioPreview) it.next()).getId());
            }
            set = CollectionsKt.toSet(arrayList);
        }
        Set<String> set2 = set;
        this.actualSelectedIds = set2;
        this.allPortfoliosSelected = set2.size() == this.availablePortfolios.size();
    }

    public final List<AccountEntity.PortfolioPreview> getAvailablePortfolios() {
        return this.availablePortfolios;
    }

    public final Set<String> getUserSelectedIds() {
        return this.userSelectedIds;
    }

    public final Set<String> getActualSelectedIds() {
        return this.actualSelectedIds;
    }

    public final boolean getAllPortfoliosSelected() {
        return this.allPortfoliosSelected;
    }
}
