package moth.mercurium.fire;

public interface FireAffinityBurnState {
    void mercurium$setFireAffinityApplies(boolean applies);

    boolean mercurium$fireAffinityApplies();

    void mercurium$primeFireAffinityDamageProgress();

    void mercurium$resetFireAffinityDamageProgress();
}
