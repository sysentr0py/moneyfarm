package com.moneyfarm.core.mappers;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.network.model.Auth0Authenticator;
import com.moneyfarm.data.network.model.MfError;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.mapper.Mapper;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Auth0ErrorMapper.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0003H\u0016¨\u0006\n"}, d2 = {"Lcom/moneyfarm/core/mappers/Auth0ErrorMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/network/model/MfError;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "<init>", "()V", "mapFrom", "from", "mapTo", TypedValues.TransitionType.S_TO, "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class Auth0ErrorMapper implements Mapper<MfError, MfErrorEntity> {
    public static final int $stable = 0;

    @Override // com.moneyfarm.domain.mapper.Mapper
    public MfErrorEntity mapFrom(MfError from) {
        Intrinsics.checkNotNullParameter(from, "from");
        if (from.getType() == MfError.TYPE.AlreadyRegistered) {
            return new MfErrorEntity.AlreadyRegistered(from.getStatusCode());
        }
        if (from.getType() == MfError.TYPE.AuthenticationFailed) {
            return new MfErrorEntity.AuthenticationFailed(from.getStatusCode(), null, null);
        }
        if (from.getType() == MfError.TYPE.EmailValidationFailed) {
            return new MfErrorEntity.EmailValidationFailed(from.getStatusCode());
        }
        if (from.getType() != MfError.TYPE.MfaRequired) {
            return from.getType() == MfError.TYPE.PasswordResetRequiredNoRecentLogin ? new MfErrorEntity.PasswordResetRequiredNoRecentLogin(from.getStatusCode()) : from.getType() == MfError.TYPE.PasswordResetRequiredDataBreach ? new MfErrorEntity.PasswordResetRequiredDataBreach(from.getStatusCode()) : from.getType() == MfError.TYPE.PasswordResetRequired ? new MfErrorEntity.PasswordResetRequired(from.getStatusCode()) : from.getType() == MfError.TYPE.ServerMaintenance ? new MfErrorEntity.ServerMaintenance(from.getStatusCode()) : from.getType() == MfError.TYPE.SuspiciousSignup ? new MfErrorEntity.SuspiciousSignup(from.getStatusCode()) : from.getType() == MfError.TYPE.TooManyAttempts ? new MfErrorEntity.TooManyAttempts(from.getStatusCode()) : Intrinsics.areEqual(from.getError(), "authorization_pending") ? new MfErrorEntity.MfaAuthorizationPending(from.getStatusCode(), from.getError()) : MfErrorEntity.EmptyError.INSTANCE;
        }
        String mfaToken = from.getMfaToken();
        if (mfaToken == null) {
            mfaToken = "";
        }
        List<Auth0Authenticator> mfaAuthenticators = from.getMfaAuthenticators();
        if (mfaAuthenticators == null) {
            mfaAuthenticators = CollectionsKt.emptyList();
        }
        return new MfErrorEntity.MfaAuthorizationRequired(mfaToken, mfaAuthenticators, from.getStatusCode());
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public MfError mapTo(MfErrorEntity to) {
        Intrinsics.checkNotNullParameter(to, "to");
        throw new IllegalStateException("This direction is not supported");
    }
}
