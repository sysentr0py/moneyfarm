package com.moneyfarm.data.mappers.account;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.publicApi.Account;
import com.moneyfarm.domain.entities.account.AccountEntity;
import com.moneyfarm.domain.entities.account.AccountProductEntity;
import com.moneyfarm.domain.mapper.Mapper;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AccountMapper.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0016J\u0010\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0003H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/moneyfarm/data/mappers/account/AccountMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/publicApi/Account;", "Lcom/moneyfarm/domain/entities/account/AccountEntity;", "accountProductMapper", "Lcom/moneyfarm/data/mappers/account/AccountProductMapper;", "<init>", "(Lcom/moneyfarm/data/mappers/account/AccountProductMapper;)V", "mapFrom", "from", "mapTo", TypedValues.TransitionType.S_TO, "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class AccountMapper implements Mapper<Account, AccountEntity> {
    private final AccountProductMapper accountProductMapper;

    public AccountMapper(AccountProductMapper accountProductMapper) {
        Intrinsics.checkNotNullParameter(accountProductMapper, "accountProductMapper");
        this.accountProductMapper = accountProductMapper;
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public AccountEntity mapFrom(Account from) {
        Intrinsics.checkNotNullParameter(from, "from");
        String id = from.getId();
        Boolean canCreatePortfolio = from.getCanCreatePortfolio();
        boolean booleanValue = canCreatePortfolio != null ? canCreatePortfolio.booleanValue() : false;
        String beneficiaryId = from.getBeneficiaryId();
        AccountProductEntity mapFrom = this.accountProductMapper.mapFrom(from.getProduct());
        List<Account.Portfolio> portfolios = from.getPortfolios();
        ArrayList arrayList = new ArrayList();
        for (Account.Portfolio portfolio : portfolios) {
            AccountEntity.PortfolioPreview portfolioPreview = portfolio.getStatus() == Account.Portfolio.Status.Active ? new AccountEntity.PortfolioPreview(portfolio.getId(), portfolio.getName()) : null;
            if (portfolioPreview != null) {
                arrayList.add(portfolioPreview);
            }
        }
        return new AccountEntity(id, booleanValue, beneficiaryId, mapFrom, arrayList);
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public Account mapTo(AccountEntity to) {
        Intrinsics.checkNotNullParameter(to, "to");
        throw new NotImplementedError("The AccountMapper doesn't support this mapping direction");
    }
}
